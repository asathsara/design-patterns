class Subject{
    constructor() {
        this.observers  = [];
    }

    subscribe(observer) {
        this.observers.push(observer);
    }

    unsubscribe(observer) {
        this.observers = this.observers.filter(obs => obs !== observer);
    }

    notify(data) {
        this.observers.forEach((observer) => observer.update(data));
    }
}

class Observer{
    constructor(name) {
    this.name = name;
    }
    
    update(data) {
    console.log(`${this.name} received update: ${data}`);
  }

}

const subject = new Subject()

const obs1 = new Observer('Observer 1');
const obs2 = new Observer('Observer 2');

subject.subscribe(obs1);
subject.subscribe(obs2);

subject.notify('New data available'); 

subject.unsubscribe(obs1);

subject.notify('Another update'); 
