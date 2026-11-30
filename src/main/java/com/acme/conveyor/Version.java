package com.acme.conveyor;

record Version(int major, int minor, int patch) {
    public String toString() {
        return "%d.%d.%d".formatted(major, minor, patch);
    }

    public static Version parse(String v) throws NumberFormatException {
        String[] split = v.split("\\.");
        if(split.length == 3)
            return new Version(Integer.parseInt(split[0]), Integer.parseInt(split[1]), Integer.parseInt(split[2]));
        else
            throw new NumberFormatException("String must be formatted in major.minor.patch format");
    }
}