/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.quickchat;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Bokang
 */
public class MessageTest {
    
    public MessageTest() {
    }

    /**
     * Test of checkMessageID method, of class Message.
     */
    @Test
    public void testCheckMessageID() {
        System.out.println("checkMessageID");
        Message instance = null;
        boolean expResult = false;
        boolean result = instance.checkMessageID();
        assertEquals(expResult, result);
        fail("The test case is a prototype.");
    }

    /**
     * Test of checkRecipientCell method, of class Message.
     */
    @Test
    public void testCheckRecipientCell() {
        System.out.println("checkRecipientCell");
        Message instance = null;
        String expResult = "";
        String result = instance.checkRecipientCell();
        assertEquals(expResult, result);
        fail("The test case is a prototype.");
    }

    /**
     * Test of createMessageHash method, of class Message.
     */
    @Test
    public void testCreateMessageHash() {
        System.out.println("createMessageHash");
        Message instance = null;
        String expResult = "";
        String result = instance.createMessageHash();
        assertEquals(expResult, result);
        fail("The test case is a prototype.");
    }

    /**
     * Test of sentMessage method, of class Message.
     */
    @Test
    public void testSentMessage() {
        System.out.println("sentMessage");
        int choice = 0;
        Message instance = null;
        String expResult = "";
        String result = instance.sentMessage(choice);
        assertEquals(expResult, result);
        fail("The test case is a prototype.");
    }

    /**
     * Test of printMessages method, of class Message.
     */
    @Test
    public void testPrintMessages() {
        System.out.println("printMessages");
        String expResult = "";
        String result = Message.printMessages();
        assertEquals(expResult, result);
        fail("The test case is a prototype.");
    }

    /**
     * Test of returnTotalMessages method, of class Message.
     */
    @Test
    public void testReturnTotalMessages() {
        System.out.println("returnTotalMessages");
        int expResult = 0;
        int result = Message.returnTotalMessages();
        assertEquals(expResult, result);
        fail("The test case is a prototype.");
    }

    /**
     * Test of displayMessage method, of class Message.
     */
    @Test
    public void testDisplayMessage() {
        System.out.println("displayMessage");
        Message instance = null;
        instance.displayMessage();
        fail("The test case is a prototype.");
    }

    /**
     * Test of getsentMessages method, of class Message.
     */
    @Test
    public void testGetsentMessages() {
        System.out.println("getsentMessages");
        String[] expResult = null;
        String[] result = Message.getsentMessages();
        assertArrayEquals(expResult, result);
        fail("The test case is a prototype.");
    }

    /**
     * Test of getstoredMessages method, of class Message.
     */
    @Test
    public void testGetstoredMessages() {
        System.out.println("getstoredMessages");
        String[] expResult = null;
        String[] result = Message.getstoredMessages();
        assertArrayEquals(expResult, result);
        fail("The test case is a prototype.");
    }

    /**
     * Test of getDisregardedMessages method, of class Message.
     */
    @Test
    public void testGetDisregardedMessages() {
        System.out.println("getDisregardedMessages");
        String[] expResult = null;
        String[] result = Message.getDisregardedMessages();
        assertArrayEquals(expResult, result);
        fail("The test case is a prototype.");
    }

    /**
     * Test of getMessageHashes method, of class Message.
     */
    @Test
    public void testGetMessageHashes() {
        System.out.println("getMessageHashes");
        String[] expResult = null;
        String[] result = Message.getMessageHashes();
        assertArrayEquals(expResult, result);
        fail("The test case is a prototype.");
    }

    /**
     * Test of getMessageIDs method, of class Message.
     */
    @Test
    public void testGetMessageIDs() {
        System.out.println("getMessageIDs");
        String[] expResult = null;
        String[] result = Message.getMessageIDs();
        assertArrayEquals(expResult, result);
        fail("The test case is a prototype.");
    }

    /**
     * Test of getSentCount method, of class Message.
     */
    @Test
    public void testGetSentCount() {
        System.out.println("getSentCount");
        int expResult = 0;
        int result = Message.getSentCount();
        assertEquals(expResult, result);
        fail("The test case is a prototype.");
    }

    /**
     * Test of getStoredCount method, of class Message.
     */
    @Test
    public void testGetStoredCount() {
        System.out.println("getStoredCount");
        int expResult = 0;
        int result = Message.getStoredCount();
        assertEquals(expResult, result);
        fail("The test case is a prototype.");
    }

    /**
     * Test of getDisregardedCount method, of class Message.
     */
    @Test
    public void testGetDisregardedCount() {
        System.out.println("getDisregardedCount");
        int expResult = 0;
        int result = Message.getDisregardedCount();
        assertEquals(expResult, result);
        fail("The test case is a prototype.");
    }

    /**
     * Test of markAsRead method, of class Message.
     */
    @Test
    public void testMarkAsRead() {
        System.out.println("markAsRead");
        Message instance = null;
        instance.markAsRead();
        fail("The test case is a prototype.");
    }

    /**
     * Test of deleteMessage method, of class Message.
     */
    @Test
    public void testDeleteMessage() {
        System.out.println("deleteMessage");
        Message instance = null;
        instance.deleteMessage();
        fail("The test case is a prototype.");
    }
    
}
