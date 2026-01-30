package com.haitao.start;

//import com.haitao.anno.EnableCommonConfig;
import com.haitao.anno.EnableCommonConfig;
import com.haitao.config.CommonConfig;
import com.haitao.config.CommonImportSelector;
import com.yihaitao.model.Country;
import com.yihaitao.model.GoodsModel;
import org.springframework.beans.factory.NoSuchBeanDefinitionException;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Import;

@SpringBootApplication
//@ComponentScan(basePackages = "com.haitao.config")
//@Import(CommonConfig.class)
//@Import(CommonImportSelector.class)
@EnableCommonConfig
public class SpringbootStartApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(SpringbootStartApplication.class, args);

		if(beanExists(context,GoodsModel.class)){
			System.out.println(" ==========>>> GoodsModel : " + context.getBean(GoodsModel.class));
		}else {
			System.out.println(" ---------->>> No Bean: GoodsModel");
		}

		if(beanExists(context,"shop")){
			System.out.println(" ==========>>> ShopModel : " + context.getBean("shop"));
		}else {
			System.out.println(" ---------->>> No Bean: ShopModel");
		}

		if(beanExists(context, Country.class)){
			System.out.println(" ==========>>> Country : " + context.getBean(Country.class));
		}else {
			System.out.println(" ---------->>> No Bean: Country");
		}

	}

	//@Bean：注入GoodsModel对象容器
//	@Bean
//	public GoodsModel goodsModel(){
//		return new GoodsModel();
//	}

	//@Bean：context.getBean("shopModel");对象默认名称是方法名 或者 @Bean@Bean("shop")
//	@Bean
//	public ShopModel shopModel(){
//		return new ShopModel();
//	}

	public static <T> boolean beanExists(ApplicationContext context,Class<T> beanType) {
		try {
			context.getBean(beanType);
			return true;
		} catch (NoSuchBeanDefinitionException e) {
			return false;
		}
	}

	public static <T> boolean beanExists(ApplicationContext context,String beanName) {
		try {
			context.getBean(beanName);
			return true;
		} catch (NoSuchBeanDefinitionException e) {
			return false;
		}
	}
}
