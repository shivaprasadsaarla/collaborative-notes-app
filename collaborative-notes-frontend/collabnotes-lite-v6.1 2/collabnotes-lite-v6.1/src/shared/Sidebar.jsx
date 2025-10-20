import React from "react";
import { Link, useLocation } from "react-router-dom";
import { Home, Folder, Settings } from "lucide-react";

export default function Sidebar() {
  const { pathname } = useLocation();

  return (
    <aside className="sidebar">
      <div>
        <div className="sidebar-top">
          <div className="brand">CollabNotes</div>
          <Link to="/new" className="new-btn">New Note</Link>
        </div>

        <nav className="sidebar-nav">
          <Link to="/" className={pathname === "/" ? "active" : ""}>
            <Home size={18} />
            <span>All Notes</span>
          </Link>
          <Link to="/categories" className={pathname === "/categories" ? "active" : ""}>
            <Folder size={18} />
            <span>Categories</span>
          </Link>
          <Link to="/settings" className={pathname === "/settings" ? "active" : ""}>
            <Settings size={18} />
            <span>Settings</span>
          </Link>
        </nav>
      </div>
    </aside>
  );
}
