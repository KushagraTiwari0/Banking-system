package models;

public class Account {

    private String accountNumber;
    private String name;
    private String phoneNumber;
    private String email;

    public Account(String accountNumber,String name,String phoneNumber,String email)
    {
        this.accountNumber=accountNumber;
        this.name=name;
        this.phoneNumber=phoneNumber;
        this.email=email;
    }

    public String getAccountNumber()
    {
        return accountNumber;
    }
    public void  setAccountNumber(String accountNumber)
    {
        this.accountNumber=accountNumber;
    }
    public String getName()
    {
        return name;
    }
    public void setName(String name)
    {
        this.name=name;
    }
    public String getPhoneNumber()
    {
        return phoneNumber;
    }
    public void setPhoneNumber(String phoneNumber)
    {
        this.phoneNumber=phoneNumber;
    }
    public String getEmail()
    {
        return email;
    }
    public void setEmail(String email)
    {
        this.email=email;
    }


    public String toString()
    {
        return "Account Details:\n" +
                "Account Number: " + accountNumber + "\n" +
                "Name: " + name + "\n" +
                "Phone: " + phoneNumber + "\n" +
                "Email: " + email + "\n";
    }

}
