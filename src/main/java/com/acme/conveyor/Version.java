package com.acme.conveyor;

record Version(int major, int minor, int patch) {
    Version {
        if (major < 0) {throw new IllegalArgumentException("major argument value cannot assume negative value");}
        else if (minor < 0) {throw new IllegalArgumentException("minor argument value cannot assume negative value");}
        else if (patch < 0) {throw new IllegalArgumentException("patch argument value cannot assume negative value");}

    }

    @Override
    public String toString() {
        return "%d.%d.%d".formatted(major, minor, patch);
    }

    /**
     * Converts a value of format major.minor.path into Version record.
     * The values for major, minor and patch must be non-negative integers, such as
     * {@code 1.2.3}.
     *
     * @param text Value in format major.minor.patch
     * @return the Version record that {@code text} represents
     * @throws IllegalArgumentException if text is null or doesn't provide three non-negative integers
     * separated by dot with no leading zeros
     */
    public static Version parse(String text) {
        if (text == null) {throw new IllegalArgumentException("String to be parsed cannot be null");}
        String[] parts = text.split("\\.", -1);

        if (parts.length != 3) {
            throw new IllegalArgumentException("String must contain exactly 3 parts. It must assume major.minor.patch format");
        }
        else if((parts[0].length() > 1 && parts[0].startsWith("0")) ||
            (parts[1].length() > 1 && parts[1].startsWith("0")) ||
            (parts[2].length() > 1 && parts[2].startsWith("0"))) {
            throw new IllegalArgumentException("No part in major.minor.patch must not contain leading zero");
        } else if(parts[0].startsWith("+") || parts[1].startsWith("+") || parts[2].startsWith("+")) {
            throw new IllegalArgumentException("No part in major.minor.patch must not begin with + sign");
        }

        try {
            return new Version(Integer.parseInt(parts[0]), Integer.parseInt(parts[1]), Integer.parseInt(parts[2]));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Error to convert parts to int. Each component in 'major.minor.patch' must be positive integers", e);
        }
    }
}