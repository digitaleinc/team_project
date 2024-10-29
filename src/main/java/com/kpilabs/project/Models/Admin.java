package com.kpilabs.project.Models;

import com.kpilabs.project.Interfaces.*;


import java.util.*;

public class Admin extends User implements IAdminable {

    public Admin()
    {

    }

    public Admin(int id, String name, String surname, String login, String password)
    {
        super(id, name, surname, login, password);
    }

    @Override
    public void banUser(final int id)
    {

    }

    @Override
    public List<User> getAllUsers()
    {
        return null;
    }

}
