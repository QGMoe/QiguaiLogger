package top.qiguaideaaaa.log.factory;

import top.qiguaideaaaa.log.logger.Logger;
import top.qiguaideaaaa.log.spi.QALServiceProvider;
import top.qiguaideaaaa.log.utils.Reporter;

import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceLoader;

public final class LoggerFactory {

    private LoggerFactory(){}
    static volatile QALServiceProvider PROVIDER;
    public static final int UNINITIALISED = 0;
    public static final int INITIALISING = 1;
    public static final int SUCCEEDED_INITIALISATION = 2;
    public static final int FAILED_INITIALISATION = 4;
    private static volatile int INITIALISATION_STATE = UNINITIALISED;
    static volatile ICoreLoggerFactory CORE_LOGGER_FACTORY;
    private static void initialize(){
        CORE_LOGGER_FACTORY = getICoreLoggerFactory();
        bind();
    }
    private static ICoreLoggerFactory getICoreLoggerFactory(){
        String userSettingFactoryClassName = System.getProperty("top.qiguaideaaaa.log.CoreLoggerFactory");
        if(userSettingFactoryClassName == null || userSettingFactoryClassName.isEmpty()){
            return null;
        }
        ICoreLoggerFactory factory = null;
        try {
            Class<?> userSettingFactoryClass = Class.forName(userSettingFactoryClassName);
            if(!ICoreLoggerFactory.class.isAssignableFrom(userSettingFactoryClass)){
                Reporter.warn("%s is not assignable from %s",userSettingFactoryClassName,ICoreLoggerFactory.class.toGenericString());
                return null;
            }
            Constructor<?> constructor = userSettingFactoryClass.getDeclaredConstructor();
            factory = (ICoreLoggerFactory) constructor.newInstance();
        } catch (ClassNotFoundException e) {
            Reporter.warn("Couldn't find class %s",userSettingFactoryClassName);
        } catch (NoSuchMethodException e) {
            Reporter.warn("Couldn't load class %s because no valid constructor can be used.",userSettingFactoryClassName);
        } catch (Exception e) {
            Reporter.error("Couldn't load class %s",e,userSettingFactoryClassName);
        }
        Reporter.info("Loaded custom CoreLoggerFactory %s",userSettingFactoryClassName);
        return factory;
    }
    private static void bind(){
        try{
            List<QALServiceProvider> providers = findServiceProviders();
            if(providers != null && !providers.isEmpty()){
                if(providers.size()>1){
                    Reporter.warn("Multi Providers found");
                }
                PROVIDER = providers.get(0);
                if(CORE_LOGGER_FACTORY!= null) PROVIDER.setICoreLoggerFactory(CORE_LOGGER_FACTORY);
                PROVIDER.initialize();
                Reporter.info("Provider bound");
                INITIALISATION_STATE = SUCCEEDED_INITIALISATION;
            }else{
                failedInitialisation(new Exception("Can't find Provider"));
            }
        }catch (Exception e){
            Reporter.error("Unexpected Error:",e);
            failedInitialisation(e);
        }
    }

    private static void failedInitialisation(Throwable e){
        INITIALISATION_STATE = FAILED_INITIALISATION;
        Reporter.error("Failed Initialisation",e);
    }

    private static List<QALServiceProvider> findServiceProviders(){
        List<QALServiceProvider> providers = new ArrayList<>();
        ServiceLoader<QALServiceProvider> serviceLoader = ServiceLoader.load(QALServiceProvider.class);
        Iterator<QALServiceProvider> iterator = serviceLoader.iterator();
        while (iterator.hasNext()){
            try{
                QALServiceProvider provider = iterator.next();
                providers.add(provider);
            }catch (Exception e){
                Reporter.warn("Can't initialise a provider:",e);
            }
        }
        return providers;
    }


    public static Logger getLogger(String name){
        ILoggerFactory factory = getILoggerFactory();
        return factory.getLogger(name);
    }
    public static Logger getLogger(Class<?> cls){
        ILoggerFactory factory = getILoggerFactory();
        return factory.getLogger(cls);
    }

    public static ILoggerFactory getILoggerFactory(){
        return getProvider().getFactory();
    }

    static QALServiceProvider getProvider(){
        if(INITIALISATION_STATE == UNINITIALISED){
            synchronized (LoggerFactory.class){
                if(INITIALISATION_STATE == UNINITIALISED){
                    INITIALISATION_STATE = INITIALISING;
                    initialize();
                }
            }
        }
        switch (INITIALISATION_STATE){
            case SUCCEEDED_INITIALISATION -> {
                return PROVIDER;
            }
            case FAILED_INITIALISATION -> throw new IllegalStateException("Initialisation has failed");
            case INITIALISING -> throw new IllegalStateException("Initialisation is progressing");
            default -> throw new IllegalStateException("Unreachable state");
        }
    }
}
