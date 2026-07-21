package model;

import java.io.Serializable;

public abstract class User implements Serializable {
    private static final long serialVersionUID = 1L;

    protected String userId;
    protected String name;
    protected String email;
    protected String phone;
    protected String password;

    public User(String userId, String name, String email, String phone, String password) {
        this.userId   = userId;
        this.name     = name;
        this.email    = email;
        this.phone    = phone;
        this.password = password;
    }

    // ── Getters ────────────────────────────────────────────────────────────────
    public String getUserId()  { return userId; }
    public String getName()    { return name; }
    public String getEmail()   { return email; }
    public String getPhone()   { return phone; }
    public String getPassword(){ return password; }

    public void setPassword(String password) { this.password = password; }

    // ── Abstract Methods (Polymorphism) ────────────────────────────────────────
    public abstract void showMenu();
    public abstract String getRole();

    public void login()  { System.out.println("  Welcome, " + name + "! [" + getRole() + "]"); }
    public void logout() { System.out.println("  Goodbye, " + name + "!"); }

    @Override
    public String toString() {
        return String.format("[%s] %s (%s) - %s", userId, name, getRole(), email);
    }
}
