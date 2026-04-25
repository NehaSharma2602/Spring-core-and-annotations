package core_container;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;

public class CoreContainerDemo {

	public static void main(String[] args) 
	{
		Resource rs = new ClassPathResource("core_container.xml"); /// file name
		BeanFactory coreContainer = new XmlBeanFactory(rs);
		
		FirstPojoClass fpc = (FirstPojoClass)coreContainer.getBean("firstPojoClass");
		fpc.message();
	}
}


