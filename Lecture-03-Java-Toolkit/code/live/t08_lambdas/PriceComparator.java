package t08_lambdas;

import java.util.Comparator;

class PriceComparator implements Comparator<MenuItem> {

    @Override
    public int compare(MenuItem a, MenuItem b) {
        return Double.compare(a.getPrice(), b.getPrice());
    }
}
