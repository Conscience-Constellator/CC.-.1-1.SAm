package CC.$.Q$Q_Grup; 

public interface Num_A$A extends
	Integr_A$A,
	FlOtng_Point_A$A
{
	interface Rvrsbl_Num1$1
		extends Num_A$A
	{
		Rvrsbl_Num1$1 Get_Rvrs();
	}

	Rvrsbl_Num1$1
		NegAt=new Rvrsbl_Num1$1()
		{
			@Override
			public byte Byt1$1(byte In)
			{return (byte)-In;}
			@Override
			public short Short1$1(short In)
			{return (short)-In;}
			@Override
			public int Int1$1(int In)
			{return -In;}
			@Override
			public long Long1$1(long In)
			{return -In;}
			@Override
			public float FlOt1$1(float In)
			{return -In;}
			@Override
			public double Dubl1$1(double In)
			{return -In;}

			@Override
			public Rvrsbl_Num1$1 Get_Rvrs()
			{return this;}
		};
}