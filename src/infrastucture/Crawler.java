package infrastructure;

import java.util.Random;

public class Crawler {

    public Float getPrice(String url) {

        Random random = new Random();

        return 3000f + random.nextFloat() * 1000f;
    }
}