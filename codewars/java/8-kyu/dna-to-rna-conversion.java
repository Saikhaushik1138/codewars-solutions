public class Bio {
    public String dnaToRna(String dna) {
        return dna.replace('T', 'U');
    }
}
        // 2. Prompt the user and read the string
import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class BioTest {
    @Test
    public void testDna() throws Exception {
        Bio b = new Bio();
        assertEquals("UUUU", b.dnaToRna("TTTT"));
    }
    
    @Test
    public void testDna2() throws Exception {
        Bio b = new Bio();
        assertEquals("GCAU", b.dnaToRna("GCAT"));
    }
}