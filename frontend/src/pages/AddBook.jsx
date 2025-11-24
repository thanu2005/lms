import React, { useState } from "react";
import API from "../api/api";

export default function AddBook() {
  const [data, setData] = useState({
    title: "",
    author: "",
    publisher: "",
    isbn: "",
    description: "",
    copies: 1
  });

  const handle = (e) =>
    setData({ ...data, [e.target.name]: e.target.value });

  const submit = async (e) => {
    e.preventDefault();
    try {
      await API.post("/books", data);
      alert("Book added successfully!");
      setData({
        title: "",
        author: "",
        publisher: "",
        isbn: "",
        description: "",
        copies: 1
      });
    } catch (err) {
      alert("Failed to add book");
    }
  };

  return (
    <div style={{ padding: 20 }}>
      <h2>Add Book</h2>

      <form onSubmit={submit} style={{ maxWidth: 420 }}>
        {Object.keys(data).map((field) => (
          <div key={field} style={{ marginBottom: 10 }}>
            <label>{field}</label>
            <input
              name={field}
              value={data[field]}
              onChange={handle}
              style={{ width: "100%" }}
            />
          </div>
        ))}
        <button type="submit">Add Book</button>
      </form>
    </div>
  );
}
