package com.example.tp6_android_grupo10.Entidad;

public class Persona {
    private int id;
    private String nombre;
    private String apellido;
    private String telefono;
    private String tipoTelefono;
    private String email;
    private String tipoEmail;
    private String direccion;
    private String fechaNacimiento;
    private String estudios;       // Guarda el RadioButton
    private String intereses;      // Guarda los CheckBoxes
    private String recibeInfo;     // Guarda "Si" o "No"

    public Persona() {
    }

    public Persona(String nombre, String apellido, String telefono,String tipoTelefono, String email,String tipoEmail,
                   String direccion, String fechaNacimiento, String estudios,
                   String intereses, String recibeInfo) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
        this.tipoTelefono = tipoTelefono;
        this.email = email;
        this.tipoEmail = tipoEmail;
        this.direccion = direccion;
        this.fechaNacimiento = fechaNacimiento;
        this.estudios = estudios;
        this.intereses = intereses;
        this.recibeInfo = recibeInfo;
    }

    // Getters y Setters de los datos básicos
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellido() { return apellido; }
    public void setApellido(String apellido) { this.apellido = apellido; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public String getTipoTelefono() {
        return tipoTelefono;
    }

    public void setTipoTelefono(String tipoTelefono) {
        this.tipoTelefono = tipoTelefono;
    }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getTipoEmail() {
        return tipoEmail;
    }

    public void setTipoEmail(String tipoEmail) {
        this.tipoEmail = tipoEmail;
    }

    public String getDireccion() { return direccion; } // Nota: O getDireccion, según prefieras
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public String getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(String fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }

    // Getters y Setters de los campos nuevos
    public String getEstudios() { return estudios; }
    public void setEstudios(String estudios) { this.estudios = estudios; }

    public String getIntereses() { return intereses; }
    public void setIntereses(String intereses) { this.intereses = intereses; }

    public String getRecibeInfo() { return recibeInfo; }
    public void setRecibeInfo(String recibeInfo) { this.recibeInfo = recibeInfo; }

    @Override
    public String toString() {
        return nombre.toUpperCase() + " " + apellido.toUpperCase() + " - " + email.toUpperCase();
    }
}