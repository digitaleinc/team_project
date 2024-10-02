package com.kpilabs.project.Interfaces;

import com.kpilabs.project.Models.*;
import java.util.*;

public interface IAdminable {
    
    public abstract void banUser(final int id);

    public abstract List<User> getAllUsers();

}
