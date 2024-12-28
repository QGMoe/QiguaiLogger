package top.qiguaideaaaa.log.spi;

import top.qiguaideaaaa.log.factory.ICoreLoggerFactory;
import top.qiguaideaaaa.log.factory.QiguaiLoggerFactory;

public class QiguaiLogServiceProvider implements QALServiceProvider{

    private final QiguaiLoggerFactory factory = new QiguaiLoggerFactory();

    public static final int UNINITIALISED = 0;
    public static final int INITIALISING = 1;
    public static final int INITIALISED = 2;
    private int INITIALISATION_STATE = UNINITIALISED;

    @Override
    public void setICoreLoggerFactory(ICoreLoggerFactory factory) {
        this.factory.setCoreLoggerFactory(factory);
    }

    @Override
    public QiguaiLoggerFactory getFactory() {
        if(this.INITIALISATION_STATE == UNINITIALISED){
            this.initialize();
        }
        return this.factory;
    }

    @Override
    public void initialize() {
        if(this.INITIALISATION_STATE == INITIALISED) return;
        this.INITIALISATION_STATE = INITIALISING;
        this.factory.initialise();
        this.INITIALISATION_STATE = INITIALISED;
    }
}
