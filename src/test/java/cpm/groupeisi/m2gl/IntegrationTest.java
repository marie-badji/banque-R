package cpm.groupeisi.m2gl;

import cpm.groupeisi.m2gl.config.AsyncSyncConfiguration;
import cpm.groupeisi.m2gl.config.EmbeddedKafka;
import cpm.groupeisi.m2gl.config.EmbeddedSQL;
import cpm.groupeisi.m2gl.config.JacksonConfiguration;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Base composite annotation for integration tests.
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@SpringBootTest(classes = { BanqueRApp.class, JacksonConfiguration.class, AsyncSyncConfiguration.class })
@EmbeddedSQL
@EmbeddedKafka
public @interface IntegrationTest {
}
