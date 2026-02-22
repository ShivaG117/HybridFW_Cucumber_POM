package com.Properties;

import org.yaml.snakeyaml.Yaml;
import java.io.InputStream;
import java.util.Map;

public class YamlReader {

        private static Map<String, Object> data;

        static {
            Yaml yaml = new Yaml();
            InputStream inputStream =
                    YamlReader.class.getClassLoader().getResourceAsStream("config.yaml");
            data = yaml.load(inputStream);
        }

        public static String getValue(String parent, String key) {
            Map<String, Object> section = (Map<String, Object>) data.get(parent);
            return section.get(key).toString();
        }
}
