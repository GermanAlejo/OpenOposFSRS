package com.german.openoposfsrs.utils;

public final class EntityEnums {

    /**
     * How hard to learn
     */
    public enum Difficulty {
        EASY(0),
        MEDIUM(1),
        HARD(2);

        private final int code;

        Difficulty(int code) {
            this.code = code;
        }

        public int getCode() {
            return this.code;
        }
    }

    /**
     * How much is currently learned
     */
    public enum State {
        PENDING(0),
        STARTED(1),
        HALF_DONE(2),
        NEAR_FINISHED(3),
        FINISHED(4);

        private final int code;

        State(int code) {
            this.code = code;
        }

        public int getCode() {
            return this.code;
        }
    }

    /**
     * How important it is to learn
     */
    public enum Weight {
        LOW(0),
        HALF(1),
        HIGHT(2);

        private final int code;

        Weight(int code) {
            this.code = code;
        }

        public int getCode() {
            return  this.code;
        }
    }
}
