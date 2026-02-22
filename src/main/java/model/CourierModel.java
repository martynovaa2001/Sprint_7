package model;

public class CourierModel  {
    private String Login;
    private String Password;
    private String FirstName;

    public CourierModel(String Login, String Password, String FirstName) {
        this.Login = Login;
        this.Password = Password;
        this.FirstName = FirstName;
    }

    public String getLogin() {
        return Login;
    }

    public void setLogin(String Login) {
        this.Login = Login;
    }

    public String getPassword() {
        return Password;
    }

    public void setPassword(String Password) {
        this.Password = Password;
    }

    public String getFirstName() {
        return FirstName;
    }

    public void setFirstName(String FirstName) {
        this.FirstName = FirstName;
    }
}
