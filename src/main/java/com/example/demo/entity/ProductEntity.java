package com.example.demo.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Date;

import com.example.demo.enums.ProductEnum;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "product")

public class ProductEntity {

	  /*  @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;   // ✅ BIGINT mapping

	    @Column(nullable = false)
	    private String name;

	    @ManyToOne
	    @JoinColumn(name = "category_id")
	    private CategoryEntity category;

	    @Column(nullable = false)
	    private BigDecimal price;   // ✅ DECIMAL(10,2)

	    @Column(name = "created_by")
	    private String createdBy;

	    @Column(name = "created_time")
	    private LocalDateTime createdTime;

	    @Column(name = "modified_by")
	    private String modifiedBy;

	    @Column(name = "modified_date")
	    private LocalDateTime modifiedDate;

	    @Column(nullable = false)
	    private Integer stock;

	    @Enumerated(EnumType.STRING)
	    @Column(nullable = false)
	    private ProductEnum status;
	}

	*/
	
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)

	private Long id;

	private String name;

	@ManyToOne
	@JoinColumn(name = "category_id")
	private CategoryEntity category;

	private BigDecimal price;

	private String createdBy;

	private Date createdDate;

	private String modifiedBy;

	private Date modifiedDate;
	
	private int stock;
	  
	private ProductEnum status;

 


}
