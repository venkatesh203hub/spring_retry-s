package com.spring.retrys.xsd;

import java.io.File;

import javax.xml.bind.JAXBContext;
import javax.xml.bind.SchemaOutputResolver;
import javax.xml.transform.Result;
import javax.xml.transform.stream.StreamResult;

import com.spring.retrys.model.account.AccountRequest;
import com.spring.retrys.model.account.AccountResponse;
import com.spring.retrys.model.customer.CustomerRequest;
import com.spring.retrys.model.customer.CustomerResponse;

public class XsdGenerator {
	
	
	///////you need to run this class to generate the xsd files from java classes
	
//	public static void main(String[] args) throws Exception {
//
//        // ✅ Create one JAXBContext for all your model classes
//        JAXBContext context = JAXBContext.newInstance(
//                CustomerRequest.class,
//                CustomerResponse.class,
//                AccountRequest.class,
//                AccountResponse.class
//        );
//
//        // ✅ Generate a single schema file containing all types
//        context.generateSchema(new SchemaOutputResolver() {
//            @Override
//            public Result createOutput(String namespaceUri, String suggestedFileName) {
//                File file = new File("src/main/resources/xsds/customer.xsd");
//                StreamResult result = new StreamResult(file);
//                result.setSystemId(file.toURI().toString());
//                System.out.println("✅ Combined XSD generated at: " + file.getAbsolutePath());
//                return result;
//            }
//        });
//    }
	
	public static void main(String[] args) throws Exception {

        // ✅ Generate 1st XSD: Customer-related types
        generateSchema(
                new Class<?>[]{CustomerRequest.class, CustomerResponse.class},
                "src/main/resources/xsds/customer.xsd"
        );

        // ✅ Generate 2nd XSD: Account-related types
        generateSchema(
                new Class<?>[]{AccountRequest.class, AccountResponse.class},
                "src/main/resources/xsds/account.xsd"
        );
    }

    private static void generateSchema(Class<?>[] classes, String outputFilePath) throws Exception {
        JAXBContext context = JAXBContext.newInstance(classes);
        context.generateSchema(new SchemaOutputResolver() {
            @Override
            public Result createOutput(String namespaceUri, String suggestedFileName) {
                File file = new File(outputFilePath);
                StreamResult result = new StreamResult(file);
                result.setSystemId(file.toURI().toString());
                System.out.println("✅ XSD generated: " + file.getAbsolutePath());
                return result;
            }
        });
    }


}

