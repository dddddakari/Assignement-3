package sait.sll.utility;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.*;

class LinkedListTest {

    /**
     * Contains the linked list that is manipulated in each test.
     */
    private LinkedListADT<String> linkedList;

    /**
     * Runs before each test
     */
    @BeforeEach
    void setUp() throws Exception {
        this.linkedList = new SLL<>();
    }

    /**
     * Runs after each test
     */
    @AfterEach
    void tearDown() throws Exception {
        this.linkedList.clear();
    }

    /**
     * Test the linked list is empty.
     */
    @Test
    void testIsEmpty() {
        assertTrue(this.linkedList.isEmpty());
        assertEquals(0, this.linkedList.size());
    }

    /**
     * Tests appending elements
     */
    @Test
    void testAppendNode() {
        this.linkedList.append("a");
        this.linkedList.append("b");
        this.linkedList.append("c");
        this.linkedList.append("d");

        assertFalse(this.linkedList.isEmpty());
        assertEquals(4, this.linkedList.size());

        assertEquals("a", this.linkedList.get(0));
        assertEquals("b", this.linkedList.get(1));
        assertEquals("c", this.linkedList.get(2));
        assertEquals("d", this.linkedList.get(3));
    }

    /**
     * Tests prepending nodes
     */
    @Test
    void testPrependNodes() {
        this.linkedList.prepend("a");
        this.linkedList.prepend("b");
        this.linkedList.prepend("c");
        this.linkedList.prepend("d");

        assertFalse(this.linkedList.isEmpty());
        assertEquals(4, this.linkedList.size());

        assertEquals("d", this.linkedList.get(0));
        assertEquals("c", this.linkedList.get(1));
        assertEquals("b", this.linkedList.get(2));
        assertEquals("a", this.linkedList.get(3));
    }

    /**
     * Tests inserting node
     */
    @Test
    void testInsertNode() {
        this.linkedList.append("a");
        this.linkedList.append("b");
        this.linkedList.append("c");
        this.linkedList.append("d");

        this.linkedList.insert("e", 2);

        assertEquals(5, this.linkedList.size());

        assertEquals("a", this.linkedList.get(0));
        assertEquals("b", this.linkedList.get(1));
        assertEquals("e", this.linkedList.get(2));
        assertEquals("c", this.linkedList.get(3));
        assertEquals("d", this.linkedList.get(4));
    }

    /**
     * Tests replacing node
     */
    @Test
    void testReplaceNode() {
        this.linkedList.append("a");
        this.linkedList.append("b");
        this.linkedList.append("c");
        this.linkedList.append("d");

        this.linkedList.set("e", 2);

        assertEquals(4, this.linkedList.size());

        assertEquals("a", this.linkedList.get(0));
        assertEquals("b", this.linkedList.get(1));
        assertEquals("e", this.linkedList.get(2));
        assertEquals("d", this.linkedList.get(3));
    }

    /**
     * Tests deleting node
     */
    @Test
    void testDeleteNode() {
        this.linkedList.append("a");
        this.linkedList.append("b");
        this.linkedList.append("c");
        this.linkedList.append("d");

        this.linkedList.remove(2);

        assertEquals(3, this.linkedList.size());

        assertEquals("a", this.linkedList.get(0));
        assertEquals("b", this.linkedList.get(1));
        assertEquals("d", this.linkedList.get(2));
    }

    /**
     * Tests finding node
     */
    @Test
    void testFindNode() {
        this.linkedList.append("a");
        this.linkedList.append("b");
        this.linkedList.append("c");
        this.linkedList.append("d");

        assertTrue(this.linkedList.contains("b"));
        assertEquals(1, this.linkedList.indexOf("b"));
        assertEquals("b", this.linkedList.get(1));
    }

    // =========================
    // ✅ EXTRA TESTS (REQUIRED)
    // =========================

    @Test
    void testRemoveFromEmpty() {
        assertThrows(IndexOutOfBoundsException.class, () -> {
            this.linkedList.remove(0);
        });
    }

    @Test
    void testInsertAtEnd() {
        this.linkedList.append("A");
        this.linkedList.insert("B", 1);

        assertEquals(2, this.linkedList.size());
        assertEquals("B", this.linkedList.get(1));
    }

    @Test
    void testClearList() {
        this.linkedList.append("A");
        this.linkedList.clear();

        assertTrue(this.linkedList.isEmpty());
    }

    @Test
    void testContainsFalse() {
        this.linkedList.append("A");

        assertFalse(this.linkedList.contains("B"));
    }

    @Test
    void testGetInvalidIndex() {
        assertThrows(IndexOutOfBoundsException.class, () -> {
            this.linkedList.get(0);
        });
    }
}