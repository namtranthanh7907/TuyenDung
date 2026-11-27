package model;

import java.io.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;

/**
 * 
 */
public class PhongVan {
	
	
	public static final String TT_CHUA = "Chưa phỏng vấn";
	public static final String TT_DA ="Đã phỏng vấn";
	public static final String TT_HUY = "Đã hủy";
	
	
	public static final String KQ_DAT ="Đạt";
	public static final String KQ_KHONG_DAT = "Không đạt";
	
	
	

    /**
     * Default constructor
     */
    public PhongVan() {
    	this.trangThaiPhongVan = TT_CHUA;
    	this.nhanXet = "";
    	this.ketQuaVongPhongVan = "";
    }

    /**
     * 
     */
    private String idPV;

    /**
     * 
     */
    private HoSoUngVien hoSo;

    /**
     * 
     */
    private ViTriTuyenDung viTri;

    /**
     * 
     */
    private String ngayPhongVan;

    /**
     * 
     */
    private String gioPhongVan;

    /**
     * 
     */
    private String hinhThuc;

    /**
     * 
     */
    private String diaDiem;

    /**
     * 
     */
    private String nguoiPhongVan;

    /**
     * 
     */
    private String trangThaiPhongVan;

    /**
     * 
     */
    private double diemPhongVan;

    /**
     * 
     */
    private String nhanXet;

    /**
     * 
     */
    private String ketQuaVongPhongVan;


    private int vong = 1;

    


    public PhongVan(String idPV, HoSoUngVien hoSo, ViTriTuyenDung viTri, String ngayPhongVan, String gioPhongVan,
			String hinhThuc, String diaDiem, String nguoiPhongVan, String trangThaiPhongVan, double diemPhongVan,
			String nhanXet, String ketQuaVongPhongVan) {
		super();
		this.idPV = idPV;
		this.hoSo = hoSo;
		this.viTri = viTri;
		this.ngayPhongVan = ngayPhongVan;
		this.gioPhongVan = gioPhongVan;
		this.hinhThuc = hinhThuc;
		this.diaDiem = diaDiem;
		this.nguoiPhongVan = nguoiPhongVan;
		boolean trangThaiHopLe = TT_CHUA.equals(trangThaiPhongVan)
				|| TT_DA.equals(trangThaiPhongVan) || TT_HUY.equals(trangThaiPhongVan);
		
		boolean diemHopLe = !Double.isNaN(diemPhongVan) && diemPhongVan >= 0 && diemPhongVan <= 10;
		
		boolean lichHopLe = TienIch.parseNgay(ngayPhongVan) != null && chuyenGio(gioPhongVan) != null;
		
		if (TT_DA.equals(trangThaiPhongVan) && diemHopLe && lichHopLe) {
			this.trangThaiPhongVan = TT_DA;
			this.diemPhongVan = diemPhongVan;
			this.nhanXet = (nhanXet == null) ? "" : nhanXet;
			
			if(KQ_DAT.equals(ketQuaVongPhongVan) || KQ_KHONG_DAT.equals(ketQuaVongPhongVan)) {
				this.ketQuaVongPhongVan = ketQuaVongPhongVan;
			} else {
				this.ketQuaVongPhongVan = "";
			}
		} else {
			this.trangThaiPhongVan = trangThaiHopLe && TT_HUY.equals(trangThaiPhongVan) ? TT_HUY : TT_CHUA;
			this.diemPhongVan = 0;
			this.nhanXet = "";
			this.ketQuaVongPhongVan = "";
		}
	}

    
	public String getIdPV() {
		return idPV;
	}


	public void setIdPV(String idPV) {
		this.idPV = idPV;
	}


	public HoSoUngVien getHoSo() {
		return hoSo;
	}


	public void setHoSo(HoSoUngVien hoSo) {
		this.hoSo = hoSo;
	}


	public ViTriTuyenDung getViTri() {
		return viTri;
	}


	public void setViTri(ViTriTuyenDung viTri) {
		this.viTri = viTri;
	}


	public String getNgayPhongVan() {
		return ngayPhongVan;
	}


	public void setNgayPhongVan(String ngayPhongVan) {
		this.ngayPhongVan = ngayPhongVan;
	}


	public String getGioPhongVan() {
		return gioPhongVan;
	}


	public void setGioPhongVan(String gioPhongVan) {
		this.gioPhongVan = gioPhongVan;
	}


	public String getHinhThuc() {
		return hinhThuc;
	}


	public void setHinhThuc(String hinhThuc) {
		this.hinhThuc = hinhThuc;
	}


	public String getDiaDiem() {
		return diaDiem;
	}


	public void setDiaDiem(String diaDiem) {
		this.diaDiem = diaDiem;
	}


	public String getNguoiPhongVan() {
		return nguoiPhongVan;
	}


	public void setNguoiPhongVan(String nguoiPhongVan) {
		this.nguoiPhongVan = nguoiPhongVan;
	}


	public String getTrangThaiPhongVan() {
		return trangThaiPhongVan;
	}



	public double getDiemPhongVan() {
		return diemPhongVan;
	}




	public String getNhanXet() {
		return nhanXet;
	}


	public void setNhanXet(String nhanXet) {
		this.nhanXet = nhanXet;
	}


	public String getKetQuaVongPhongVan() {
		return ketQuaVongPhongVan;
	}


	
	
	

	public int getVong() {
		return vong;
	}
	
	public void setVong(int vong) {
		if(vong >= 1 && TT_CHUA.equals(trangThaiPhongVan)
				&& (ngayPhongVan == null || ngayPhongVan.trim().isEmpty())) {
			this.vong = vong;
		}
	}

	
	

	//chuyen chuoi gio phong van thanh LocalTime
	private static LocalTime chuyenGio(String gio) {
		if(gio == null || gio.trim().isEmpty()) {
			return null;
		}
		try {
			return LocalTime.parse(gio.trim(),
				DateTimeFormatter.ofPattern("H:mm"));
		} catch(DateTimeParseException e) {
			return null;
		}
	}
	
	//kiem mot chuoi ky tu co null hay khong
	private static String kiemTraNull(String s) {
		return s == null ? "" : s;
	}
	
	
	
	

    /**
     * @param ngay 
     * @param gio 
     * @return
     */
	
	//dat lich phong van bang ngay va gio duoc cung cap
    public boolean datLich(String ngay, String gio) {
        if(TT_DA.equals(trangThaiPhongVan) || TT_HUY.equals(trangThaiPhongVan)) {
        	return false;
        }
        
        LocalDate ngayPV = TienIch.parseNgay(ngay);
        LocalTime gioPV = chuyenGio(gio);
        
        if(ngayPV == null || gioPV == null) {
        	return false;
        }
        
        LocalDateTime thoiDiemPV = LocalDateTime.of(ngayPV, gioPV);
        
        if(!thoiDiemPV.isAfter(LocalDateTime.now())) {
        	return false;
        }    
        
        this.ngayPhongVan = ngayPV.format(DateTimeFormatter.ofPattern("dd/MM/uuuu"));
        this.gioPhongVan = gioPV.format(DateTimeFormatter.ofPattern("H:mm"));
        this.trangThaiPhongVan = TT_CHUA;
        return true;
    }

    


	/**
     * @param ngayMoi 
     * @param gioMoi 
     * @return
     */
    
    //thay doi lich phong van
    public boolean doiLich(String ngayMoi, String gioMoi) {
        return datLich(ngayMoi, gioMoi);
    }

    /**
     * @return
     */
    
    //huy mot cuoc phong van
    public boolean huyPhongVan() {
    	if(TT_DA.equals(trangThaiPhongVan) || TT_HUY.equals(trangThaiPhongVan)) {
        	return false;
        }
        
        this.trangThaiPhongVan = TT_HUY;
        return true;
    }

    /**
     * @param diem 
     * @param nhanXet 
     * @return
     */
    
    // Đánh giá ứng viên sau phỏng vấn bằng điểm và nhận xét
    public boolean  chamDiem(double diem, String nhanXet) {
        if(Double.isNaN(diem) || diem < 0 || diem > 10) {
        	return false;
        }
        
        if (!TT_CHUA.equals(trangThaiPhongVan)) {
            return false;
        }
        
        // Tránh trường hợp tính điểm trước khi ngày phỏng vấn diễn ra. (BS)
        LocalDate ngay = TienIch.parseNgay(ngayPhongVan);
        LocalTime gio = chuyenGio(gioPhongVan);
        
        if (ngay == null || gio == null) {
        	return false;
        }
        LocalDateTime thoiDiemPV = LocalDateTime.of(ngay, gio);
        
        if(LocalDateTime.now().isBefore(thoiDiemPV)) {
        	return false; //
        }            
        
        this.diemPhongVan = diem;
        this.nhanXet = (nhanXet == null) ? "" : nhanXet;
        this.trangThaiPhongVan = TT_DA;
        
        return true;
    	
    }

    /**
     * @param diemChuan 
     * @return
     */
    
    //kiem tra ung vien da dat vong phong van va co diem dat muc hay chua
    public boolean kiemTraDat(double diemChuan) {
    	return TT_DA.equals(trangThaiPhongVan) && diemPhongVan >= diemChuan;
    }

    /**
     * @param ketQua 
     * @return
     */
    
    //cap nhat ket qua phong van sau khi da phong van
    public boolean capNhatKetQua(String ketQua) {
    	if(!TT_DA.equals(trangThaiPhongVan)) {
    		return false;
    	}
    	
    	if(!KQ_DAT.equals(ketQua) && !KQ_KHONG_DAT.equals(ketQua)) {
    		return false;
    	}
    	
    	if(ketQuaVongPhongVan != null && !ketQuaVongPhongVan.trim().isEmpty()) {
    		return false;
    	}
    	
        this.ketQuaVongPhongVan = ketQua;
        return true;
    }

    /**
     * @return
     */
    
    //tra ve thong tin chi tiet cuoc phong van
    public String layThongTinPhongVan() {
        String ten = (hoSo == null) ? "" : kiemTraNull(hoSo.getHoTen());
        
        return kiemTraNull(idPV) + " | Vong " + vong + " | " + ten
        		+ " | " + kiemTraNull(ngayPhongVan) + " " + kiemTraNull(gioPhongVan)
        		+ " | " + kiemTraNull(hinhThuc) + " - " + kiemTraNull(diaDiem)
        		+ " | Nguoi PV: " + kiemTraNull(nguoiPhongVan)
        		+ " | " + kiemTraNull(trangThaiPhongVan)
        		+ " | Diem: " + String.format(Locale.ROOT, "%.2f", diemPhongVan)
        		+ " | KQ: " + kiemTraNull(ketQuaVongPhongVan);
    }
    
    public String toString() {
    	return layThongTinPhongVan();
    }

}