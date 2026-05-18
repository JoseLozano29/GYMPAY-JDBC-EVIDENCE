package com.gympay.model;

public class Cliente {
    private int id;
    private String dni;
    private String name;
    private String email;
    private String phone;
    private String address;
    private String notes;
    private String photoUrl;
    private String status;

    public Cliente() {}

    public Cliente(int id, String dni, String name) {
        this.id = id;
        this.dni = dni;
        this.name = name;
    }

    // Getters y Setters (todos los campos)
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getDni() { return dni; }
    public void setDni(String dni) { this.dni = dni; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
    public String getPhotoUrl() { return photoUrl; }
    public void setPhotoUrl(String photoUrl) { this.photoUrl = photoUrl; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @Override
    public String toString() {
        return String.format("Cliente{id=%d, dni='%s', name='%s', email='%s'}", id, dni, name, email);
    }
}