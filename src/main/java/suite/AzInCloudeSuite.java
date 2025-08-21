package suite;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;
import runners.*;

import static org.junit.runners.Suite.*;

@RunWith(Suite.class)
@SuiteClasses({
            LoginRunner.class,
            HomeRunner.class,
            SliderRunner.class,
            BlogRunner.class,
            LanguageRunner.class,
            ContactRunner.class

})

public class AzInCloudeSuite {
}
//