class NameCollection{

    constructor() {
        this.names = [];
    }
    add(name) {
        this.names.push(name);
    }

    getIterator() {
        return new NameIterator(this.names);
    }
}

class NameIterator{

    constructor(names) {
        this.index = 0;
        this.names = names;
    }

    hasNext() {
        return this.index < this.names.length;
    }

    next() {
        return this.names[this.index++];
    }
}

const collection = new NameCollection();
collection.add('Alice');
collection.add('Bob');
collection.add('Charlie');

const iterator = collection.getIterator();

while (iterator.hasNext()) {
    console.log(iterator.next());
}


