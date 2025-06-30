class UpperCaseStrategy {
  format(text) {
    return text.toUpperCase();
  }
}

class LowerCaseStrategy {
  format(text) {
    return text.toLowerCase();
  }
}

class CapitalizeStrategy {
  format(text) {
    return text
      .toLowerCase()
      .replace(/\b\w/g, (char) => char.toUpperCase());
  }
}

class TextFormatter {
  setStrategy(strategy) {
    this.strategy = strategy;
  }

  format(text) {
    if (!this.strategy) {
      throw new Error('Strategy not set');
    }
    return this.strategy.format(text);
  }
}

const formatter = new TextFormatter();

formatter.setStrategy(new UpperCaseStrategy());
console.log(formatter.format('hello world')); 

formatter.setStrategy(new LowerCaseStrategy());
console.log(formatter.format('Hello World')); 

formatter.setStrategy(new CapitalizeStrategy());
console.log(formatter.format('hello world example')); 
