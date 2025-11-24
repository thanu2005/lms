import React from "react";
import { Link, useNavigate } from "react-router-dom";

export default function Navbar() {
  const nav = useNavigate();
  const token = localStorage.getItem("token");
  const role = localStorage.getItem("role");

  const logout = () => {
    localStorage.removeItem("token");
    localStorage.removeItem("role");
    nav("/login");
  };

  return (
    <nav style={{ padding: 10, background: "#eee" }}>
      <Link to="/books" style={{ marginRight: 10, fontWeight: "bold" }}>
        Librario
      </Link>

      {!token && (
        <>
          <Link to="/login" style={{ marginRight: 10 }}>
            Login
          </Link>
          <Link to="/register">Register</Link>
        </>
      )}

      {token && (
        <>
          {(role === "ROLE_ADMIN" || role === "ROLE_LIBRARIAN") && (
            <Link to="/add-book" style={{ marginRight: 10 }}>
              Add Book
            </Link>
          )}

          <button onClick={logout}>Logout</button>
        </>
      )}
    </nav>
  );
}
