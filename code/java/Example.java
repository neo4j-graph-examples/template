// Add your the driver dependency to your pom.xml build.gradle etc.
// Java Driver Dependency: https://central.sonatype.com/artifact/org.neo4j.driver/neo4j-java-driver-all/6.5.0/jar
// Reactive Streams https://central.sonatype.com/artifact/org.reactivestreams/reactive-streams/1.0.4/jar
// download jars into current directory
// java -cp "*" Example.java

import java.util.Map;
import org.neo4j.driver.*;
import static org.neo4j.driver.Values.parameters;

public class Example {

  public static void main(String...args) {

    var driver = GraphDatabase.driver("neo4j+s://demo.neo4jlabs.com:7687",
            AuthTokens.basic("mUser","s3cr3t"));

    var queryConfig = QueryConfig.builder()
            .withDatabase("movies")
            .build();

    var cypherQuery = """
                MATCH (m:Movie {title:$movieTitle})<-[:ACTED_IN]-(a:Person)
                RETURN a.name as actorName""";

    driver.executableQuery(cypherQuery)
            .withParameters(Map.of("movieTitle","The Matrix"))
            .withConfig(queryConfig)
            .execute()
            .records()
            .forEach(record -> System.out.println(record.get("actorName").asString()));

    driver.close();
  }
}
