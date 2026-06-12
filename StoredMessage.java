/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.quickchat;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;





import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class StoredMessage {

    private static final String FILE_NAME =
            "storedMessages.json";

    public static void saveMessages(
            String[] storedMessages,
            String[] messageIDs,
            String[] messageHashes,
            String[] recipients,
            String[] senders,
            int storedCount) {

        Gson gson = new Gson();

        MessageData data = new MessageData();

        data.storedMessages = storedMessages;
        data.messageIDs = messageIDs;
        data.messageHashes = messageHashes;
        data.recipients = recipients;
        data.senders = senders;
        data.storedCount = storedCount;

        try {

            FileWriter writer =
                    new FileWriter(FILE_NAME);

            gson.toJson(data, writer);

            writer.flush();
            writer.close();

        } catch (IOException e) {

            System.out.println(
                    "Error saving stored messages.");
        }
    }

    public static MessageData loadMessages() {

        Gson gson = new Gson();

        try {

            FileReader reader =
                    new FileReader(FILE_NAME);

            MessageData data =
                    gson.fromJson(
                            reader,
                            MessageData.class);

            reader.close();

            if (data != null) {
                return data;
            }

        } catch (IOException e) {

            System.out.println(
                    "No stored messages file found.");
        }

        return new MessageData();
    }

    // ==========================
    // DATA CLASS
    // ==========================

    public static class MessageData {

        public String[] storedMessages =
                new String[100];

        public String[] messageIDs =
                new String[100];

        public String[] messageHashes =
                new String[100];

        public String[] recipients =
                new String[100];

        public String[] senders =
                new String[100];

        public int storedCount = 0;
    }
}