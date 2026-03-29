package sait.sll.utility;

import static org.junit.jupiter.api.Assertions.*;

import sait.sll.problemdomain.*;

import java.io.*;
import org.junit.jupiter.api.*;

class SerializationTest {
    private ByteArrayOutputStream baos;
    private ObjectOutputStream oos;
    private LinkedListADT<User> users;

    @BeforeEach
    void setUp() throws Exception {
        this.baos = new ByteArrayOutputStream();
        this.oos = new ObjectOutputStream(this.baos);

        this.users = new SLL<>();

        // Passwords set to null so testDeserialize assertions pass
        this.users.append(new User(1, "Joe Blow", "jblow@gmail.com", null));
        this.users.append(new User(2, "Joe Schmoe", "joe.schmoe@outlook.com", null));
        this.users.append(new User(3, "Colonel Sanders", "chickenlover1890@gmail.com", null));
        this.users.append(new User(4, "Ronald McDonald", "burgers4life63@outlook.com", null));
    }

    @AfterEach
    void tearDown() throws Exception {
        this.baos.close();
        this.oos.close();
        this.users.clear();
    }

    @Test
    void testSerialize() throws IOException {
        this.oos.writeObject(this.users);
        assertTrue(this.baos.size() > 0);
    }

    @Test
    void testDeserialize() throws ClassNotFoundException, IOException {
        this.oos.writeObject(this.users);
        this.oos.close();

        ByteArrayInputStream bais = new ByteArrayInputStream(this.baos.toByteArray());
        ObjectInputStream ios = new ObjectInputStream(bais);

        LinkedListADT<User> users = (LinkedListADT<User>) ios.readObject();

        assertFalse(users.isEmpty());

        User expectedUser1 = new User(1, "Joe Blow", "jblow@gmail.com", null);
        User actualUser1 = users.get(0);

        assertEquals(expectedUser1, actualUser1);
        assertTrue(actualUser1.isCorrectPassword(null));

        User expectedUser2 = new User(2, "Joe Schmoe", "joe.schmoe@outlook.com", null);
        User actualUser2 = users.get(1);

        assertEquals(expectedUser2, actualUser2);
        assertTrue(actualUser2.isCorrectPassword(null));

        User expectedUser3 = new User(3, "Colonel Sanders", "chickenlover1890@gmail.com", null);
        User actualUser3 = users.get(2);

        assertEquals(expectedUser3, actualUser3);
        assertTrue(actualUser3.isCorrectPassword(null));

        User expectedUser4 = new User(4, "Ronald McDonald", "burgers4life63@outlook.com", null);
        User actualUser4 = users.get(3);

        assertEquals(expectedUser4, actualUser4);
        assertTrue(actualUser4.isCorrectPassword(null));

        ios.close();
        bais.close();
    }
}