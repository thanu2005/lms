import React, { useEffect, useState } from "react";
import api from "../api/api";

export default function BookList() {
  const [books, setBooks] = useState([]);
  const [q, setQ] = useState("");

  const fetchBooks = async () => {
    // if search text exists, use /books/search
    if (q.trim() !== "") {
      const res = await api.get(`/books/search?q=${encodeURIComponent(q)}`);
      setBooks(res.data);
    } else {
      const res = await api.get("/books");
      setBooks(res.data);
    }
  };

  useEffect(() => {
    fetchBooks(); // load all books once on page load
  }, []);

  return (
    <div style={{ padding: 20 }}>
      <h2>Books</h2>

      <div style={{ maxWidth: 420 }}>
        <input
          placeholder="Search by title"
          value={q}
          onChange={(e) => setQ(e.target.value)}
        />
        <button onClick={fetchBooks}>Search</button>
      </div>

      <div style={{ marginTop: 12 }}>
        {books.map((b) => (
          <div key={b.id} className="card" style={{ marginBottom: 10 }}>
            <strong>{b.title}</strong> — {b.author || "Unknown"} <br />
            <small>
              Available: {b.available}/{b.copies}
            </small>
          </div>
        ))}
      </div>
    </div>
  );
}
