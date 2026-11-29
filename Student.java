String grade() {
    if (average() >= 85) {
        return "A";
    } else if (average() >= 80) {
        return "B";
    } else if (average() >= 70) {
        return "C";
    } else if (average() >= 60) {
        return "D";
    } else {
        return "F";
    }
}
