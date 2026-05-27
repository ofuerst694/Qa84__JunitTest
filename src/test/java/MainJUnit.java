import static org.junit.jupiter.api.Assertions.*;

public class MainJUnit {
    public static void main(String[] args) {
       int a= 5, b=5;
       assertTrue(a==b);
       assertFalse(a != b);
//        assertFalse(a == b);//predpolagaetsja

        String s1 = "Hello", s2 = "Hello";
        assertEquals(s1, s2);
//        assertNotEquals(s1, s2);

        String s3 = null;
        assertNull(s3);
    //    assertNotNull(s3);

        fail("Not yet implemented");
        System.out.println("the end");

    }
}
