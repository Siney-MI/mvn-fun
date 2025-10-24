package com.mycompany.app;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

class FactorizerImpl implements Factorizer {

    // 1. private static Variable, Lazy mit null initialisiert
    private static Factorizer instance = null;

    /**
     * 2. Return reference to singleton instance of (hidden) implementation
     * class that implements the {@link Factorizer} interface.
     *
     * @return reference to instance that implements the {@link Factorizer}
     * interface
     */
    static Factorizer getInstance() {
        if (instance == null) {
            instance = new FactorizerImpl();
        }
        return instance;
    }

    // 3. privater Constructor
    private FactorizerImpl() {
    }

    private record Factors(int n, List<Integer> factors) {};

    @Override
    public void run(String[] args) {
        Stream.of(args)

                .map(arg -> {
                    Optional<Integer> oi;
                    try {
                        oi = Optional.of(Integer.parseInt(arg));
                    } catch (NumberFormatException e) {
                        oi = Optional.empty();
                    }
                    return oi;
                })

                .flatMap(oi -> oi.isEmpty() ? Stream.empty() : Stream.of(oi.get()))
                // .map(arg -> n)
                // 1. map(n -> factorize(n))

                .map(n -> new Factors(n, factorize(n)))

                .forEach(f -> {
                    var isPrime = f.factors().size()==1? " (prime number)" : "";
                    System.out.println(
                            String.format(" - n=%d -> %s%s", f.n(), f.factors(), isPrime));
                });
    }

    @Override
    public List<Integer> factorize(Integer n) {
        if(n < 0)
            throw  new IllegalArgumentException(String.format("illegal negative parameter : %d", n));

        List<Integer> factors = new ArrayList<Integer>();

        if (n == 0 || n==1) {
            factors.add(n);
        } else {
            // use number of 2s that divide n
            while (n % 2 == 0) {
                factors.add(2);
                n /= 2;
            }
            // n must be odd at this point. We can skip one element (Note i = i + 2)
            for(int i = 3; i <= Math.sqrt(n); i += 2){
                // While i divides n, use i and divide n
                while(n % i == 0) {
                    factors.add(i);
                    n /= i;
                }
            }
            //n is prime number greater than 2
            if (n > 2){
                factors.add(n);
            }
        }
        return factors;
    }

}