import org.example.Main;
import org.junit.Assert;
import org.junit.Test;

public class CezarTest {
    @Test
    public void test1(){
        Assert.assertEquals(Main.szyfrCezara("abc", 3), "def");
    }
    @Test
    public void test2(){
        Assert.assertEquals(Main.szyfrCezara("xyz", 3), "abc");
    }
    @Test
    public void test3(){
        Assert.assertEquals(Main.szyfrCezara("def", -3), "abc");
    }
    @Test
    public void test4(){
        Assert.assertEquals(Main.szyfrCezara("abc", 29), "def");
    }
    @Test
    public void test5(){
        Assert.assertEquals(Main.szyfrCezara("ab cd", 2), "cd ef");
    }
}
