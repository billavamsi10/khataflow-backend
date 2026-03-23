package com.flow.dto;

public class AuthResponse {
    private boolean success;
    private String message;
    private String token;
    private String firstName;
    private String lastName;
    private String email;
    private String businessName;

    public static AuthResponse ok(String token, String firstName, String lastName,
                                   String email, String businessName) {
        AuthResponse r = new AuthResponse();
        r.success      = true;
        r.message      = "Success";
        r.token        = token;
        r.firstName    = firstName;
        r.lastName     = lastName;
        r.email        = email;
        r.businessName = businessName;
        return r;
    }

    public static AuthResponse error(String message) {
        AuthResponse r = new AuthResponse();
        r.success = false;
        r.message = message;
        return r;
    }

    public boolean isSuccess()       { return success; }
    public String getMessage()       { return message; }
    public String getToken()         { return token; }
    public String getFirstName()     { return firstName; }
    public String getLastName()      { return lastName; }
    public String getEmail()         { return email; }
    public String getBusinessName()  { return businessName; }

    public void setSuccess(boolean v)       { this.success = v; }
    public void setMessage(String v)        { this.message = v; }
    public void setToken(String v)          { this.token = v; }
    public void setFirstName(String v)      { this.firstName = v; }
    public void setLastName(String v)       { this.lastName = v; }
    public void setEmail(String v)          { this.email = v; }
    public void setBusinessName(String v)   { this.businessName = v; }
}