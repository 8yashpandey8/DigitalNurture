import os

base_dir = r"c:\Users\yashp\Downloads\New folder\DigitalNurture-5.0-JavaFSE\Week1_EngineeringConcepts\DesignPatterns"

pom_template = """<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
  xsi:schemaLocation="http://maven.apache.org/POM/4.0.0 https://maven.apache.org/xsd/maven-4.0.0.xsd">
  <modelVersion>4.0.0</modelVersion>
  <groupId>com.cognizant.dn5.{pkg}</groupId>
  <artifactId>{artifactId}</artifactId>
  <version>1.0.0</version>
  <packaging>jar</packaging>
  <properties>
    <java.version>17</java.version>
    <maven.compiler.source>17</maven.compiler.source>
    <maven.compiler.target>17</maven.compiler.target>
    <junit.version>5.10.2</junit.version>
  </properties>
  <dependencies>
    <dependency>
      <groupId>org.junit.jupiter</groupId>
      <artifactId>junit-jupiter</artifactId>
      <version>${{junit.version}}</version>
      <scope>test</scope>
    </dependency>
  </dependencies>
  <build>
    <plugins>
      <plugin>
        <groupId>org.apache.maven.plugins</groupId>
        <artifactId>maven-surefire-plugin</artifactId>
        <version>3.2.5</version>
      </plugin>
    </plugins>
  </build>
</project>
"""

exercises = [
    {
        "folder": "Exercise3_BuilderPattern",
        "pkg_name": "builder",
        "artifact_id": "exercise-builder",
        "readme": "# Builder Pattern\\n\\nDemonstrates the Builder design pattern with a Computer builder.\\n\\n## How to run\\n`mvn clean test`",
        "src_files": {
            "Computer.java": """package com.cognizant.dn5.builder;

public class Computer {
    private String hdd;
    private String ram;
    private boolean isGraphicsCardEnabled;
    private boolean isBluetoothEnabled;

    public String getHdd() { return hdd; }
    public String getRam() { return ram; }
    public boolean isGraphicsCardEnabled() { return isGraphicsCardEnabled; }
    public boolean isBluetoothEnabled() { return isBluetoothEnabled; }

    private Computer(ComputerBuilder builder) {
        this.hdd = builder.hdd;
        this.ram = builder.ram;
        this.isGraphicsCardEnabled = builder.isGraphicsCardEnabled;
        this.isBluetoothEnabled = builder.isBluetoothEnabled;
    }

    public static class ComputerBuilder {
        private String hdd;
        private String ram;
        private boolean isGraphicsCardEnabled;
        private boolean isBluetoothEnabled;

        public ComputerBuilder(String hdd, String ram) {
            this.hdd = hdd;
            this.ram = ram;
        }

        public ComputerBuilder setGraphicsCardEnabled(boolean isGraphicsCardEnabled) {
            this.isGraphicsCardEnabled = isGraphicsCardEnabled;
            return this;
        }

        public ComputerBuilder setBluetoothEnabled(boolean isBluetoothEnabled) {
            this.isBluetoothEnabled = isBluetoothEnabled;
            return this;
        }

        public Computer build() {
            return new Computer(this);
        }
    }
}
"""
        },
        "test_files": {
            "ComputerTest.java": """package com.cognizant.dn5.builder;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ComputerTest {
    @Test
    void testComputerBuilder() {
        Computer comp = new Computer.ComputerBuilder("500 GB", "2 GB")
                .setBluetoothEnabled(true)
                .setGraphicsCardEnabled(true)
                .build();
        
        assertEquals("500 GB", comp.getHdd());
        assertEquals("2 GB", comp.getRam());
        assertTrue(comp.isBluetoothEnabled());
        assertTrue(comp.isGraphicsCardEnabled());
    }
}
"""
        }
    },
    {
        "folder": "Exercise4_ProxyPattern",
        "pkg_name": "proxy",
        "artifact_id": "exercise-proxy",
        "readme": "# Proxy Pattern\\n\\nDemonstrates the Proxy design pattern.\\n\\n## How to run\\n`mvn clean test`",
        "src_files": {
            "Image.java": "package com.cognizant.dn5.proxy;\n\npublic interface Image {\n    void display();\n}\n",
            "RealImage.java": """package com.cognizant.dn5.proxy;

public class RealImage implements Image {
    private String fileName;

    public RealImage(String fileName) {
        this.fileName = fileName;
        loadFromDisk(fileName);
    }

    private void loadFromDisk(String fileName) {
        System.out.println("Loading " + fileName);
    }

    @Override
    public void display() {
        System.out.println("Displaying " + fileName);
    }
}
""",
            "ProxyImage.java": """package com.cognizant.dn5.proxy;

public class ProxyImage implements Image {
    private RealImage realImage;
    private String fileName;

    public ProxyImage(String fileName) {
        this.fileName = fileName;
    }

    @Override
    public void display() {
        if (realImage == null) {
            realImage = new RealImage(fileName);
        }
        realImage.display();
    }
}
"""
        },
        "test_files": {
            "ProxyImageTest.java": """package com.cognizant.dn5.proxy;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

class ProxyImageTest {
    @Test
    void testProxyImage() {
        Image image = new ProxyImage("test.jpg");
        
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
        
        // First display will load and display
        image.display();
        String output = outContent.toString();
        assertTrue(output.contains("Loading test.jpg"));
        assertTrue(output.contains("Displaying test.jpg"));
        
        outContent.reset();
        
        // Second display will only display
        image.display();
        output = outContent.toString();
        assertFalse(output.contains("Loading test.jpg"));
        assertTrue(output.contains("Displaying test.jpg"));
        
        System.setOut(System.out);
    }
}
"""
        }
    },
    {
        "folder": "Exercise5_ObserverPattern",
        "pkg_name": "observer",
        "artifact_id": "exercise-observer",
        "readme": "# Observer Pattern\\n\\nDemonstrates the Observer design pattern.\\n\\n## How to run\\n`mvn clean test`",
        "src_files": {
            "Observer.java": "package com.cognizant.dn5.observer;\n\npublic interface Observer {\n    void update(float temp, float humidity, float pressure);\n}\n",
            "Subject.java": "package com.cognizant.dn5.observer;\n\npublic interface Subject {\n    void registerObserver(Observer o);\n    void removeObserver(Observer o);\n    void notifyObservers();\n}\n",
            "WeatherData.java": """package com.cognizant.dn5.observer;

import java.util.ArrayList;
import java.util.List;

public class WeatherData implements Subject {
    private List<Observer> observers;
    private float temperature;
    private float humidity;
    private float pressure;

    public WeatherData() {
        observers = new ArrayList<>();
    }

    @Override
    public void registerObserver(Observer o) {
        observers.add(o);
    }

    @Override
    public void removeObserver(Observer o) {
        observers.remove(o);
    }

    @Override
    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(temperature, humidity, pressure);
        }
    }

    public void setMeasurements(float temperature, float humidity, float pressure) {
        this.temperature = temperature;
        this.humidity = humidity;
        this.pressure = pressure;
        notifyObservers();
    }
}
""",
            "CurrentConditionsDisplay.java": """package com.cognizant.dn5.observer;

public class CurrentConditionsDisplay implements Observer {
    private float temperature;
    private float humidity;
    private Subject weatherData;

    public CurrentConditionsDisplay(Subject weatherData) {
        this.weatherData = weatherData;
        weatherData.registerObserver(this);
    }

    @Override
    public void update(float temperature, float humidity, float pressure) {
        this.temperature = temperature;
        this.humidity = humidity;
    }
    
    public float getTemperature() { return temperature; }
    public float getHumidity() { return humidity; }
}
"""
        },
        "test_files": {
            "ObserverTest.java": """package com.cognizant.dn5.observer;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ObserverTest {
    @Test
    void testObserverPattern() {
        WeatherData weatherData = new WeatherData();
        CurrentConditionsDisplay display = new CurrentConditionsDisplay(weatherData);
        
        weatherData.setMeasurements(80, 65, 30.4f);
        
        assertEquals(80.0f, display.getTemperature());
        assertEquals(65.0f, display.getHumidity());
        
        weatherData.setMeasurements(82, 70, 29.2f);
        assertEquals(82.0f, display.getTemperature());
    }
}
"""
        }
    },
    {
        "folder": "Exercise6_StrategyPattern",
        "pkg_name": "strategy",
        "artifact_id": "exercise-strategy",
        "readme": "# Strategy Pattern\\n\\nDemonstrates the Strategy design pattern.\\n\\n## How to run\\n`mvn clean test`",
        "src_files": {
            "PaymentStrategy.java": "package com.cognizant.dn5.strategy;\n\npublic interface PaymentStrategy {\n    boolean pay(int amount);\n}\n",
            "CreditCardStrategy.java": """package com.cognizant.dn5.strategy;

public class CreditCardStrategy implements PaymentStrategy {
    private String name;
    private String cardNumber;
    private String cvv;
    private String dateOfExpiry;

    public CreditCardStrategy(String nm, String ccNum, String cvv, String expiryDate) {
        this.name = nm;
        this.cardNumber = ccNum;
        this.cvv = cvv;
        this.dateOfExpiry = expiryDate;
    }

    @Override
    public boolean pay(int amount) {
        System.out.println(amount + " paid with credit/debit card");
        return true;
    }
}
""",
            "PaypalStrategy.java": """package com.cognizant.dn5.strategy;

public class PaypalStrategy implements PaymentStrategy {
    private String emailId;
    private String password;

    public PaypalStrategy(String email, String pwd) {
        this.emailId = email;
        this.password = pwd;
    }

    @Override
    public boolean pay(int amount) {
        System.out.println(amount + " paid using Paypal.");
        return true;
    }
}
""",
            "ShoppingCart.java": """package com.cognizant.dn5.strategy;

public class ShoppingCart {
    private int amount = 0;

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public boolean pay(PaymentStrategy paymentMethod) {
        return paymentMethod.pay(amount);
    }
}
"""
        },
        "test_files": {
            "StrategyTest.java": """package com.cognizant.dn5.strategy;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StrategyTest {
    @Test
    void testStrategyPattern() {
        ShoppingCart cart = new ShoppingCart();
        cart.setAmount(100);
        
        PaymentStrategy paypal = new PaypalStrategy("test@example.com", "password");
        assertTrue(cart.pay(paypal));
        
        PaymentStrategy cc = new CreditCardStrategy("John Doe", "1234", "123", "12/25");
        assertTrue(cart.pay(cc));
    }
}
"""
        }
    },
    {
        "folder": "Exercise7_DecoratorPattern",
        "pkg_name": "decorator",
        "artifact_id": "exercise-decorator",
        "readme": "# Decorator Pattern\\n\\nDemonstrates the Decorator design pattern.\\n\\n## How to run\\n`mvn clean test`",
        "src_files": {
            "Coffee.java": "package com.cognizant.dn5.decorator;\n\npublic interface Coffee {\n    double getCost();\n    String getDescription();\n}\n",
            "SimpleCoffee.java": """package com.cognizant.dn5.decorator;

public class SimpleCoffee implements Coffee {
    @Override
    public double getCost() {
        return 1.0;
    }

    @Override
    public String getDescription() {
        return "Simple Coffee";
    }
}
""",
            "CoffeeDecorator.java": """package com.cognizant.dn5.decorator;

public abstract class CoffeeDecorator implements Coffee {
    protected final Coffee decoratedCoffee;

    public CoffeeDecorator(Coffee c) {
        this.decoratedCoffee = c;
    }

    public double getCost() {
        return decoratedCoffee.getCost();
    }

    public String getDescription() {
        return decoratedCoffee.getDescription();
    }
}
""",
            "MilkDecorator.java": """package com.cognizant.dn5.decorator;

public class MilkDecorator extends CoffeeDecorator {
    public MilkDecorator(Coffee c) {
        super(c);
    }

    public double getCost() {
        return super.getCost() + 0.5;
    }

    public String getDescription() {
        return super.getDescription() + ", Milk";
    }
}
""",
            "SugarDecorator.java": """package com.cognizant.dn5.decorator;

public class SugarDecorator extends CoffeeDecorator {
    public SugarDecorator(Coffee c) {
        super(c);
    }

    public double getCost() {
        return super.getCost() + 0.2;
    }

    public String getDescription() {
        return super.getDescription() + ", Sugar";
    }
}
"""
        },
        "test_files": {
            "DecoratorTest.java": """package com.cognizant.dn5.decorator;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DecoratorTest {
    @Test
    void testDecoratorPattern() {
        Coffee coffee = new SimpleCoffee();
        assertEquals(1.0, coffee.getCost(), 0.001);
        assertEquals("Simple Coffee", coffee.getDescription());
        
        coffee = new MilkDecorator(coffee);
        assertEquals(1.5, coffee.getCost(), 0.001);
        assertEquals("Simple Coffee, Milk", coffee.getDescription());
        
        coffee = new SugarDecorator(coffee);
        assertEquals(1.7, coffee.getCost(), 0.001);
        assertEquals("Simple Coffee, Milk, Sugar", coffee.getDescription());
    }
}
"""
        }
    },
    {
        "folder": "Exercise8_CommandPattern",
        "pkg_name": "command",
        "artifact_id": "exercise-command",
        "readme": "# Command Pattern\\n\\nDemonstrates the Command design pattern.\\n\\n## How to run\\n`mvn clean test`",
        "src_files": {
            "Command.java": "package com.cognizant.dn5.command;\n\npublic interface Command {\n    void execute();\n}\n",
            "Light.java": """package com.cognizant.dn5.command;

public class Light {
    private boolean isOn = false;
    
    public void turnOn() {
        isOn = true;
        System.out.println("Light is on");
    }
    
    public void turnOff() {
        isOn = false;
        System.out.println("Light is off");
    }
    
    public boolean isOn() {
        return isOn;
    }
}
""",
            "LightOnCommand.java": """package com.cognizant.dn5.command;

public class LightOnCommand implements Command {
    private Light light;

    public LightOnCommand(Light light) {
        this.light = light;
    }

    @Override
    public void execute() {
        light.turnOn();
    }
}
""",
            "LightOffCommand.java": """package com.cognizant.dn5.command;

public class LightOffCommand implements Command {
    private Light light;

    public LightOffCommand(Light light) {
        this.light = light;
    }

    @Override
    public void execute() {
        light.turnOff();
    }
}
""",
            "RemoteControl.java": """package com.cognizant.dn5.command;

public class RemoteControl {
    private Command command;

    public void setCommand(Command command) {
        this.command = command;
    }

    public void pressButton() {
        command.execute();
    }
}
"""
        },
        "test_files": {
            "CommandTest.java": """package com.cognizant.dn5.command;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CommandTest {
    @Test
    void testCommandPattern() {
        Light light = new Light();
        Command lightOn = new LightOnCommand(light);
        Command lightOff = new LightOffCommand(light);
        
        RemoteControl remote = new RemoteControl();
        
        remote.setCommand(lightOn);
        remote.pressButton();
        assertTrue(light.isOn());
        
        remote.setCommand(lightOff);
        remote.pressButton();
        assertFalse(light.isOn());
    }
}
"""
        }
    }
]

for ex in exercises:
    folder_path = os.path.join(base_dir, ex["folder"])
    os.makedirs(folder_path, exist_ok=True)
    
    # Write pom.xml
    with open(os.path.join(folder_path, "pom.xml"), "w") as f:
        f.write(pom_template.format(pkg=ex["pkg_name"], artifactId=ex["artifact_id"]))
        
    # Write README.md
    with open(os.path.join(folder_path, "README.md"), "w") as f:
        f.write(ex["readme"])
        
    # Write src files
    src_dir = os.path.join(folder_path, "src", "main", "java", "com", "cognizant", "dn5", ex["pkg_name"])
    os.makedirs(src_dir, exist_ok=True)
    for file_name, content in ex["src_files"].items():
        with open(os.path.join(src_dir, file_name), "w") as f:
            f.write(content)
            
    # Write test files
    test_dir = os.path.join(folder_path, "src", "test", "java", "com", "cognizant", "dn5", ex["pkg_name"])
    os.makedirs(test_dir, exist_ok=True)
    for file_name, content in ex["test_files"].items():
        with open(os.path.join(test_dir, file_name), "w") as f:
            f.write(content)

print("All exercises created successfully!")
