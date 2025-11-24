import React, { useState } from "react";
import API from "../api/api";
import { useNavigate } from "react-router-dom";

export default function Register() {
  const [fullName, setFullName] = useState("");
  const [email, setEmail] = useState("");
  const [password, setPass] = useState("");
  const nav = useNavigate();

  const submit = async (e) => {
    e.preventDefault();

    try {
      await API.post("/auth/register", {
        fullName,
        email,
        password,
        role: "MEMBER"
      });

      alert("Registration successful!");
      nav("/login");
    } catch (err) {
      alert("Failed to register");
    }
  };

  return (
    <div style={{ padding: 20 }}>
      <h2>Register</h2>

      <form onSubmit={submit} style={{ maxWidth: 420 }}>
        <label>Full Name</label>
        <input
          value={fullName}
          onChange={(e) => setFullName(e.target.value)}
          style={{ width: "100%", marginBottom: 10 }}
        />

        <label>Email</label>
        <input
          type="email"
          value={email}
          onChange={(e) => setEmail(e.target.value)}
          style={{ width: "100%", marginBottom: 10 }}
        />

        <label>Password</label>
        <input
          type="password"
          value={password}
          onChange={(e) => setPass(e.target.value)}
          style={{ width: "100%", marginBottom: 10 }}
        />

        <button type="submit">Register</button>
      </form>
    </div>
  );
}
