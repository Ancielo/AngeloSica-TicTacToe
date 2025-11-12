/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package tittactoejdk8;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author 146189
 */
public class BoardTest {
    
    public BoardTest() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    /**
     * Test of getNextMark method, of class Board.
     */
    @Test
    public void testGetNextMark() {
        System.out.println("getNextMark");
        Board instance = new Board();
        int expResult = 0;
        int result = instance.getNextMark();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getCellContent method, of class Board.
     */
    @Test
    public void testGetCellContent() {
        System.out.println("getCellContent");
        int position = 0;
        Board instance = new Board();
        int expResult = 0;
        int result = instance.getCellContent(position);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of isValidMove method, of class Board.
     */
    @Test
    public void testIsValidMove() {
        System.out.println("isValidMove");
        int move = 0;
        Board instance = new Board();
        boolean expResult = false;
        boolean result = instance.isValidMove(move);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of applyMove method, of class Board.
     */
    @Test
    public void testApplyMove() {
        System.out.println("applyMove");
        int move = 0;
        Board instance = new Board();
        instance.applyMove(move);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of isEnded method, of class Board.
     */
    @Test
    public void testIsEnded() {
        System.out.println("isEnded");
        Board instance = new Board();
        boolean expResult = false;
        boolean result = instance.isEnded();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getWinner method, of class Board.
     */
    @Test
    public void testGetWinner() {
        System.out.println("getWinner");
        Board instance = new Board();
        int expResult = 0;
        int result = instance.getWinner();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getOpponentMark method, of class Board.
     */
    @Test
    public void testGetOpponentMark() {
        System.out.println("getOpponentMark");
        int mark = 0;
        int expResult = 0;
        int result = Board.getOpponentMark(mark);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}
