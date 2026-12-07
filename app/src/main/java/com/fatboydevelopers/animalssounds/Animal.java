package com.fatboydevelopers.animalssounds;

/** The animals shown in the app, with the picture, name and sound of each. */
enum Animal {
    BIRD(R.drawable.bird, R.string.bird, R.raw.bird),
    CAT(R.drawable.cat, R.string.cat, R.raw.cat),
    COW(R.drawable.cow, R.string.cow, R.raw.cow),
    DOG(R.drawable.dog, R.string.dog, R.raw.dog),
    DUCK(R.drawable.duck, R.string.duck, R.raw.duck),
    ELEPHANT(R.drawable.elephant, R.string.elephant, R.raw.elephant),
    GOAT(R.drawable.goat, R.string.goat, R.raw.goat),
    HORSE(R.drawable.horse, R.string.horse, R.raw.horse),
    LION(R.drawable.lion, R.string.lion, R.raw.lion),
    MONKEY(R.drawable.monkey, R.string.monkey, R.raw.monkey),
    OWL(R.drawable.owl, R.string.owl, R.raw.owl),
    PARROT(R.drawable.parrot, R.string.parrot, R.raw.parrot),
    PEACOCK(R.drawable.peacock, R.string.peacock, R.raw.peacock),
    ROOSTER(R.drawable.rooster, R.string.rooster, R.raw.rooster),
    SHEEP(R.drawable.sheep, R.string.sheep, R.raw.sheep);

    final int image;
    final int name;
    final int sound;

    Animal(int image, int name, int sound) {
        this.image = image;
        this.name = name;
        this.sound = sound;
    }
}
