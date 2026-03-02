import org.junit.jupiter.api.Assertions;
import org.testng.annotations.Test;

public class PosterManagerTest {

    Poster item1 = new Poster("Бладшот", 12030, 16, "боевик", 0);
    Poster item2 = new Poster("Вперед", 3050, 6, "мультфильм", 0);
    Poster item3 = new Poster("Отель Белград", 0305, 6, "комедия", 0);
    Poster item4 = new Poster("Джентельмены", 0213, 18, "боевик", 0);
    Poster item5 = new Poster("Человек-невидимка", 0305, 18, "ужасы", 0);
    Poster item6 = new Poster("Тролли", 301, 6, "мультфильм", 1);
    Poster item7 = new Poster("Номер один", 301, 12, "комедия", 1);

    @Test
    public void directOrder() {
        PosterManager manag = new PosterManager();
        manag.save(item1);
        manag.save(item2);
        manag.save(item3);
        Poster[] expected = {item1, item2, item3};
        Poster[] actual = manag.findAll();
        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void reverseOrder() {
        PosterManager manag = new PosterManager();
        manag.save(item1);
        manag.save(item2);
        manag.save(item3);
        Poster[] expected = {item3, item2, item1};
        Poster[] actual = manag.findLast();
        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void reverseOrderForReverseOrder() {
        PosterManager manag = new PosterManager(6);
        manag.save(item1);
        manag.save(item2);
        manag.save(item3);
        manag.save(item4);
        manag.save(item5);
        manag.save(item6);
        manag.save(item7);
        // item7, item6, item5, item4, item3, item2, item1
        Poster[] expected = {item7, item6, item5, item4, item3, item2};
        Poster[] actual = manag.findLast();
        Assertions.assertArrayEquals(expected, actual);

    }

}

