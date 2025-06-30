// Step 1: Define the different types of objects
class Admin {
  constructor(name) {
    this.name = name;
    this.role = 'Admin';
  }

  access() {
    return `${this.name} has full access.`;
  }
}

class Editor {
  constructor(name) {
    this.name = name;
    this.role = 'Editor';
  }

  access() {
    return `${this.name} can edit content.`;
  }
}

class Viewer {
  constructor(name) {
    this.name = name;
    this.role = 'Viewer';
  }

  access() {
    return `${this.name} can view content only.`;
  }
}


class UserFactory {
  static createUser(name, type) {
    switch (type) {
      case 'admin':
        return new Admin(name);
      case 'editor':
        return new Editor(name);
      case 'viewer':
        return new Viewer(name);
      default:
        throw new Error('Invalid user type');
    }
  }
}


const user1 = UserFactory.createUser('Alice', 'admin');
const user2 = UserFactory.createUser('Bob', 'viewer');

console.log(user1.access()); 
console.log(user2.access()); 
