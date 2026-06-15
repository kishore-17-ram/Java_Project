package Project;


	public class ParcelDAO {
	    Parcel parcel = new Parcel();

	    public void addParcel(int id, String src, String dest, int days) {
	        parcel.setParcelId(id);
	        parcel.setSource(src);
	        parcel.setDestination(dest);
	        parcel.setDeliveryDays(days);
	        parcel.setStatus("Booked");
	        System.out.println("Parcel Added Successfully");
	    }

	    public void showStatus() {
	        System.out.println("Current Status: " + parcel.getStatus());
	    }

	    public void updateStatus(String newStatus) {
	        parcel.setStatus(newStatus);
	        System.out.println("Status Updated Successfully");
	    }

	    public void estimateDelivery() {
	        System.out.println("Estimated Delivery: " + parcel.getDeliveryDays() + " days");
	    }

	    public void viewParcel() {
	        System.out.println("Parcel ID: " + parcel.getParcelId());
	        System.out.println("Source: " + parcel.getSource());
	        System.out.println("Destination: " + parcel.getDestination());
	        System.out.println("Status: " + parcel.getStatus());
	        System.out.println("Delivery Days: " + parcel.getDeliveryDays());
	    }
	}

