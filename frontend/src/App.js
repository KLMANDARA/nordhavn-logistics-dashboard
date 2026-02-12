
import { useEffect, useState } from "react";

export default function App() {

  const [loggedIn, setLoggedIn] = useState(
    localStorage.getItem("loggedIn") === "true"
  );

  if (!loggedIn) {
    return <Login onLogin={() => {
      localStorage.setItem("loggedIn", "true");
      setLoggedIn(true);
    }} />;
  }

  return <Dashboard onLogout={() => {
    localStorage.removeItem("loggedIn");
    setLoggedIn(false);
  }} />;
}

/* ---------------- LOGIN ---------------- */

function Login({ onLogin }) {

  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");

  const submit = (e) => {
    e.preventDefault();
    if (email.trim() && password.trim()) {
      onLogin();
    } else {
      alert("Enter credentials");
    }
  };

  return (
    <div style={{ padding: 40 }}>
      <h2>NordHavn Logistics – Internal Access</h2>

      <form onSubmit={submit}>
        <div>
          <label>Email</label><br />
          <input value={email} onChange={e => setEmail(e.target.value)} />
        </div>

        <div style={{ marginTop: 10 }}>
          <label>Password</label><br />
          <input type="password" value={password} onChange={e => setPassword(e.target.value)} />
        </div>

        <button style={{ marginTop: 15 }}>Login</button>
      </form>
    </div>
  );
}

/* ---------------- DASHBOARD ---------------- */

function Dashboard({ onLogout }) {

  const [shipments, setShipments] = useState([]);
  const [filtered, setFiltered] = useState([]);

  const [country, setCountry] = useState("");
  const [type, setType] = useState("");

  useEffect(() => {
    loadShipments();
  }, []);

  const loadShipments = async () => {

    const res = await fetch("http://localhost:8080/api/shipments");
    const data = await res.json();

    const withRisk = await Promise.all(
      data.map(async s => {
        const r = await fetch(
          `http://localhost:8080/api/shipments/${s.id}/risk`
        );
        const risk = await r.json();
        return { ...s, risk };
      })
    );

    setShipments(withRisk);
    setFiltered(withRisk);
  };

  const applyFilter = () => {

    let list = shipments;

    if (country) {
      list = list.filter(s =>
        s.originCountry === country ||
        s.destinationCountry === country
      );
    }

    if (type) {
      list = list.filter(s =>
        s.shipmentType === type
      );
    }

    setFiltered(list);
  };

  const badge = level => ({
    padding: "4px 8px",
    borderRadius: "6px",
    color: "white",
    background:
      level === "HIGH" ? "red" :
      level === "MEDIUM" ? "orange" : "green"
  });

  return (
    <div style={{ padding: "20px" }}>

      <div style={{ display: "flex", justifyContent: "space-between" }}>
        <h2>Operational Control Dashboard</h2>
        <button onClick={onLogout}>Logout</button>
      </div>

      <div style={{ marginBottom: "12px" }}>
        Filter by Country:
        <input onChange={e => setCountry(e.target.value)} />

        Filter by Type:
        <input onChange={e => setType(e.target.value)} />

        <button onClick={applyFilter}>Apply</button>
      </div>

      <table border="1" cellPadding="6">
        <thead>
          <tr>
            <th>ID</th>
            <th>From</th>
            <th>To</th>
            <th>Type</th>
            <th>Status</th>
            <th>Risk</th>
            <th>Early warnings</th>
            <th>ML confidence</th>
          </tr>
        </thead>

        <tbody>
          {filtered.map(s => (
            <tr key={s.id}>
              <td>{s.id}</td>
              <td>{s.originCountry}</td>
              <td>{s.destinationCountry}</td>
              <td>{s.shipmentType}</td>
              <td>{s.status}</td>
              <td>
                <span style={badge(s.risk.riskLevel)}>
                  {s.risk.riskLevel}
                </span>
              </td>
              <td>{s.risk.reasons.join(", ")}</td>
              <td>{s.risk.mlConfidence.toFixed(2)}</td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}
