import React, { useContext } from "react";
import { ThemeContext } from "../context/ThemeContext";
import { AuthContext } from "../context/AuthContext";
import { Sun, Moon } from "lucide-react";

export default function Settings() {
  const { theme, setTheme } = useContext(ThemeContext);
  const { logout, currentUser } = useContext(AuthContext);

  const clearAllNotes = () => {
    if (!confirm("Clear all notes for this user? This cannot be undone.")) return;
    const key = `notes_${currentUser || "guest"}`;
    localStorage.removeItem(key);
    location.reload();
  };

  return (
    <div style={{ maxWidth: 720, margin: "0 auto" }}>
      <h2 style={{ marginTop: 0 }}>Settings</h2>
      <p className="muted">Customize your app preferences.</p>

      {/* Appearance Section */}
      <div
        style={{
          marginTop: 18,
          background: "var(--card)",
          padding: 18,
          borderRadius: 12,
          boxShadow: "0 6px 18px rgba(2,6,23,0.04)",
        }}
      >
        <h3 style={{ marginBottom: 10 }}>Appearance</h3>
        <div style={{ display: "flex", gap: 16, alignItems: "center", flexWrap: "wrap" }}>
          <div>
            Theme: <strong>{theme}</strong>
          </div>
          <div
            className="theme-switch"
            style={{
              display: "flex",
              gap: 8,
              alignItems: "center",
            }}
          >
            <button
              className={`ghost ${theme === "light" ? "active" : ""}`}
              onClick={() => setTheme("light")}
              title="Light mode"
              style={{
                display: "flex",
                alignItems: "center",
                gap: 6,
                padding: "6px 12px",
                borderRadius: 8,
                border: theme === "light" ? "1px solid var(--border)" : "none",
                background: theme === "light" ? "var(--bg)" : "transparent",
              }}
            >
              <Sun size={18} /> Light
            </button>
            <button
              className={`ghost ${theme === "dark" ? "active" : ""}`}
              onClick={() => setTheme("dark")}
              title="Dark mode"
              style={{
                display: "flex",
                alignItems: "center",
                gap: 6,
                padding: "6px 12px",
                borderRadius: 8,
                border: theme === "dark" ? "1px solid var(--border)" : "none",
                background: theme === "dark" ? "var(--bg)" : "transparent",
              }}
            >
              <Moon size={18} /> Dark
            </button>
          </div>
        </div>
      </div>

      {/* Data Section */}
      <div
        style={{
          marginTop: 24,
          background: "var(--card)",
          padding: 18,
          borderRadius: 12,
          border: "1px solid rgba(0,0,0,0.05)",
        }}
      >
        <h3 style={{ marginBottom: 10 }}>Data</h3>
        <p className="muted">
          Remove stored notes for the currently logged-in user.
        </p>
        <div style={{ display: "flex", gap: 12, marginTop: 14 }}>
          <button className="danger" onClick={clearAllNotes}>
            Clear All Notes
          </button>
          <button className="ghost" onClick={logout}>
            Logout
          </button>
        </div>
      </div>
    </div>
  );
}
