package simulation;

import java.util.Random;

/**
 * The ONLY source of randomness in the whole simulation.
 * Every class that needs a random number receives a RandomSource instead of
 * creating its own Random. One seed -> the whole run is repeatable.
 */
public class RandomSource {
    private final Random rng;

    public RandomSource(long seed) {
        this.rng = new Random(seed);
    }

    /** True with probability p (e.g. bernoulli(0.6) is true about 60% of the time). */
    public boolean bernoulli(double p) {
        return rng.nextDouble() < p;
    }

    /** A bell-curve number with the given mean (mu) and standard deviation (sd). */
    public double gaussian(double mu, double sd) {
        return mu + sd * rng.nextGaussian();
    }

    /** Random whole number from 0 up to (but not including) bound. */
    public int nextInt(int bound) {
        return rng.nextInt(bound);
    }

    public double nextDouble() {
        return rng.nextDouble();
    }
}
