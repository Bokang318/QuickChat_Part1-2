/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quickchat;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;


import java.io.FileWriter;
import java.io.IOException;
import java.io.FileReader;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author Bokang
 */
public class StoredMessage {
    private static final String FILE_PATH = "messages.json";
    
    private final Gson gson = new GsonBuilder().setPrettyPrinting().create();
    
    public boolean saveMessages(Message[] messages, int messageCount)
    {
      List<Message> toSave = new ArrayList<>();
      for(int i = 0; i < messageCount; i++)
      {
          if(messages[i] != null)
          {
              toSave.add(messages[i]);
          }
      }
      
      try(FileWriter writer = new FileWriter(FILE_PATH))
      {
          gson.toJson(toSave,writer);
          System.out.println("[StoredMessage]"+ toSave.size()+
                  " message(s) saved to " + FILE_PATH+ ".");
          return true;
      }
      catch (IOException e) {
            System.out.println("[StoredMessage] Error could not save file: "
            + e.getMessage());
            return false;
        }
    }
    
    
    public List<Message> loadedMessages()
    {
        try(FileReader reader = new FileReader(FILE_PATH))
      {
          Type listType = new TypeToken<List<Message>>() {}.getType();
          List<Message> loaded = gson.fromJson(reader, listType);
          
          if(loaded == null)
          {
              System.out.println("[StoredMessage] messages.json is empty , starting fresh.");
              return new ArrayList<>();
          }
          System.out.println("[StoredMessages]" + loaded.size()+
                      " message(s) loaded from "+ FILE_PATH+ ".");
              return loaded;
      }
      catch (IOException e) {
            System.out.println("[StoredMessage] No existing "+FILE_PATH
            +"found starting fresh.");
            return new ArrayList<>();
        }
    }
    
    public int getTotalStoredCount()
    {
        return loadedMessages().size();
    }
    
    public String getFilePath()
    {
        return FILE_PATH;
    }
}
