package com.kpilabs.project.Models;

public abstract class User {
    
    private int id;
    private String name;
    private String surname;
    private String login;
    private String password;

    public User()
    {

    }

    public User(final int id, final String name, final String surname, final String login, final String password)
    {
        this.id = id;
        this.name = name;
        this.surname = surname;
        this.login = login;
        this.password = password;
    }

    public boolean setId(final int id)
    {
        this.id = id;
        return true;
    }

    public final int getId()
    {
        return id;
    }

    public boolean setName(final String name)
    {
        if(name == null)
        {
            return false;
        }

        this.name = name;
        return true;
    }

    public boolean setSurname(final String surname)
    {
        if(surname == null)
        {
            return false;
        }

        this.surname = surname;
        return true;
    }


    public boolean setLogin(final String login)
    {
        if(login == null)
        {
            return false;
        }

        this.login = login;
        return true;
    }


    public boolean setPassword(final String password)
    {
        if(password == null)
        {
            return false;
        }

        this.password = password;
        return true;
    }


    public final String getName()
    {
        return this.name;
    }

    public final String getSurname()
    {
        return this.surname;
    }


    public final String getLogin()
    {
        return this.login;
    }


    public final String getPassword()
    {
        return this.password;
    }


}
