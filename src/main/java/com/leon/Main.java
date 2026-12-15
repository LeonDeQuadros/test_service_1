package com.leon;
import java.util.Map;

import org.apache.commons.text.StringSubstitutor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.yaml.snakeyaml.Yaml;
import org.yaml.snakeyaml.constructor.Constructor;

import com.google.common.collect.ImmutableList;

public class Main{
    public static void main(String args[]){
        System.out.println("Test Service 1");
        Logger log = LogManager.getLogger(Main.class); log.error("hello");

        System.out.println(StringSubstitutor.replace("Hello ${name}!", Map.of("name", "World")));

        new Yaml(new Constructor(SomeClass.class));

        ImmutableList.of("a", "b", "c");
    }
}

class SomeClass{
    
}