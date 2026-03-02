package collecton3;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class UsePhone {
	
	public static void main(String[] args) {
		
		Phone p1=new Phone(12,"oppo3","blue","oppo3",12000,true);
		Phone p2=new Phone(14,"oppo3","white","opp3",2000,false);
		Phone p3=new Phone(15,"oppo3","black","3one",25000,true);
		Phone p4=new Phone(17,"realme","pink","reno",10000,false);
		Phone p5=new Phone(18,"samsung","purple","galaxy",13000,true);
		
		List<Phone> phones=Arrays.asList(p1,p2,p3,p4,p5);
		
		// print all the values
		
//		phones.forEach(x->{
//			System.out.println(x);
//	});
//		
		// print the white color phone only
		
	//	List<Phone> whitephone=phones.stream().filter(x->x.getColor().equals("white")).collect(Collectors.toList());
//		
		     // methodes using for toList()
		
		
	//	whitephone.forEach(y-> {
	//		System.out.println(y);
	//	});
//		
//		//print only the brand and I am getting only single values to use map() methode
//		
	List<String>brands=phones.stream().map(x->x.getBrand()).collect(Collectors.toList());
//		
		brands.forEach(x->
			{System.out.println(x);});

		//		});
		
//		List<Float>prices=phones.stream().map(x->x.getPrice()).collect(Collectors.toList());
//		
//		prices.forEach(y->{
//			System.out.println(y);
//		});
		
		// print the phone prices morethan 12000 print the brand 
		
//		List<String>brand=phones.stream().filter(x->x.getPrice()>12000).map(x->x.getBrand()).collect(Collectors.toList());
//		
//		brand.forEach(y->{
//			System.out.println(y);
//		});
		
		// count of the phone
		
//		
	//	long count=phones.stream().count();
//		System.out.println(count);
		
		// I want print the warranty mobile count
		
//		long count=phones.stream().filter(x->x.isWarranty==false).count();
//		System.out.println(count);
		
		//I want price the maximum price
//		
	//	Float maxprice=phones.stream().map(x->x.getPrice()).max(Comparable::compareTo).get();
//		
//		System.out.println(maxprice);
		
//		String minprice=phones.stream().map(x->x.getBrand()).min(Comparable::compareTo).get();
//		System.out.println(minprice);
		
		
		
		
//	Phone maxphone=phones.stream().max(Comparator.comparing(Phone::getPrice)).get();
//	System.out.println(maxphone);
//	
//	Phone minphone=phones.stream().min(Comparator.comparing(Phone::getPrice)).get();
//    System.out.println(minphone);
	
		// to sort   descending order 
//    
		
		//st<Integer> ids=phones.stream().map(x->x.getId()).sorted(Comparator.reverseOrder()).collect(Collectors.toList());  //sorted() ascending
//    System.out.println(ids);
//    // to sort acending order
//   
	//	List<Float>price=phones.stream().map(x->x.getPrice()).sorted().collect(Collectors.toList());
//    System.out.println(price);
		
		// to sort object assending order
		
//		
		//List<Phone>price=phones.stream().sorted(Comparator.comparing(Phone::getPrice)).collect(Collectors.toList());
//		price.forEach(x->{
//		
		
	//	System.out.println(x);
//		});
		
		// to sort object in desendind  order
//		List<Phone>price=phones.stream().sorted(Comparator.comparing(Phone::getPrice).reversed()).collect(Collectors.toList());
//		price.forEach(x->{
//			System.out.println(x);
//		});
		
		// skip methode
		
//		List<Phone> skiptwo=phones.stream().skip(2).collect(Collectors.toList());
//		
//		skiptwo.forEach(x->{
//		
	//	System.out.println(x);
//		});
		
		// limit methode
		
//		List<Phone>limitTwo=phones.stream().limit(3).collect(Collectors.toList());
//		
//		limitTwo.forEach(x->{
//			System.out.println(x);
//		});
		
		//maximum 3 objects
//		List<Phone>limitTwo=phones.stream().sorted(Comparator.comparing(Phone::getPrice).reversed()).limit(3).collect(Collectors.toList());
//		
//		limitTwo.forEach(x->{
//			System.out.println(x);
//		});
		
		// remove the duplicates using distinct methode
//		List<String>UniqueBrand=phones.stream().map(x->x.getBrand()).distinct().collect(Collectors.toList());
//		
//		UniqueBrand.forEach(x->{
//			System.out.println(x);
//		});
		
		
		// to use findfirst mathode
		
//		Phone minphone=phones.stream().sorted(Comparator.comparing(Phone::getPrice)).findFirst().get();
//		
//		System.out.println(minphone);
		
		
		//
		
//		boolean anymatchbrand=phones.stream().anyMatch(x->x.getBrand().equals("samsung"));
//		System.out.println(anymatchbrand);
//		
		
		
		// methods using for toset()
		
	//	Set<String>setphones=phones.stream().map(x->x.getBrand()).collect(Collectors.toSet());
	//	System.out.println("Phone"+setphones);
	//	setphones.forEach(x->{
	//		System.out.println(x);
	//	});
		
		// methods using for tomap
		
		Map<Integer, Phone> mapphone=phones.stream().collect(Collectors.toMap(x->x.getId(),y->y));
//		
		mapphone.forEach((x,y)->{
			System.out.println(x+" "+y); 
		});
		
		// methode using summingint () //it is used to sum the values
//    
//		int totalprice=phones.stream().collect(Collectors.summingInt(x->x.getId()));
//    
//    System.out.println(totalprice);
		
		// methode using groupingby() // it is used to group the records
		
		Map<String,Long>groupby=phones.stream().collect(Collectors.groupingBy(x->x.getBrand(),Collectors.counting()));
		
		groupby.forEach((x,y)->{
			System.out.println(x+"="+y);
		});
		
		
		// modify the data to using set methods
		
//		List<Phone>xl=phones.stream().map(x->{
//			if (x.getPrice()>10000) {
//				x.setPrice(x.getPrice()-x.getPrice()*10/100);
//			}
//			return x;
//		}).collect(Collectors.toList());	
//		System.out.println(phones);
				
	
		}
}



class Phone {
	private int id;
	private String brand;
	private String color;
	private String model;
	private float price;
	boolean isWarranty;
	
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getBrand() {
		return brand;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
	public String getColor() {
		return color;
	}
	public void setColor(String color) {
		this.color = color;
	}
	public String getModel() {
		return model;
	}
	public void setModel(String model) {
		this.model = model;
	}
	public float getPrice() {
		return price;
	}
	public void setPrice(float price) {
		this.price = price;
	}
	public boolean isWarranty() {
		return isWarranty;
	}
	public void setWarranty(boolean isWarranty) {
		this.isWarranty = isWarranty;
	}
	
	public  Phone(int id, String brand, String color, String model, float price, boolean isWarranty) {
		this.id = id;
		this.brand = brand;
		this.color = color;
		this.model = model;
		this.price = price;
		this.isWarranty = isWarranty;
	}
	
	@Override
	public String toString() {
		return "phone [id=" + id + ", brand=" + brand + ", color=" + color + ", model=" + model + ", price=" + price
				+ ", isWarranty=" + isWarranty + "]";
	}
	
}	
	
	
	
	
