module rest {
	requires com.fasterxml.jackson.databind;
	requires com.fasterxml.jackson.core;
	requires spring.beans;
	requires spring.boot;
	requires spring.boot.autoconfigure;
	requires spring.context;
	requires spring.core;
	requires spring.web;

	requires transitive shopping.core;
	requires transitive shopping.fxutil;

	exports shopping.rest;
	opens shopping.rest to spring.beans, spring.context, spring.web;


}