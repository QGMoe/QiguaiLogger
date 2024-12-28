module top.qiguaideaaaa.log.qiguailogger {
    uses top.qiguaideaaaa.log.spi.QALServiceProvider;
    provides top.qiguaideaaaa.log.spi.QALServiceProvider with top.qiguaideaaaa.log.spi.QiguaiLogServiceProvider;
    requires javafx.controls;
    opens top.qiguaideaaaa.log;
    opens top.qiguaideaaaa.log.spi;
    opens top.qiguaideaaaa.log.prefix;
    opens top.qiguaideaaaa.log.cell;
    opens top.qiguaideaaaa.log.factory;
    opens top.qiguaideaaaa.log.list;
    opens top.qiguaideaaaa.log.panel;
    opens top.qiguaideaaaa.log.config;
    opens top.qiguaideaaaa.log.utils;
    exports top.qiguaideaaaa.log;
    exports top.qiguaideaaaa.log.cell;
    exports top.qiguaideaaaa.log.factory;
    exports top.qiguaideaaaa.log.panel.javafx;
    exports top.qiguaideaaaa.log.prefix;
    exports top.qiguaideaaaa.log.list;
    exports top.qiguaideaaaa.log.panel;
    exports top.qiguaideaaaa.log.spi;
    exports top.qiguaideaaaa.log.config;
    exports top.qiguaideaaaa.log.utils;
    exports top.qiguaideaaaa.log.logger;
    opens top.qiguaideaaaa.log.logger;
    exports top.qiguaideaaaa.log.logger.redirect;
    opens top.qiguaideaaaa.log.logger.redirect;
}