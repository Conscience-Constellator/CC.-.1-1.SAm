package CC.$.Q$Q;

public interface Rtrnr<IO_Typ> extends
	Bool1$1,ChR1$1,
	FlOt1$1,Dubl1$1,
	Byt1$1,Short1$1,
	Int1$1,Long1$1,
	Point1$1<IO_Typ,IO_Typ>
{
	@Override
	default boolean Bool1$1(boolean In)
	{return In;}
	@Override
	default char ChR1$1(char In)
	{return In;}
	@Override
	default float FlOt1$1(float In)
	{return In;}
	@Override
	default double Dubl1$1(double In)
	{return In;}
	@Override
	default byte Byt1$1(byte In)
	{return In;}
	@Override
	default short Short1$1(short In)
	{return In;}
	@Override
	default int Int1$1(int In)
	{return In;}
	@Override
	default long Long1$1(long In)
	{return In;}
	@Override
	default IO_Typ Point1$1(IO_Typ In)
	{return In;}

	Rtrnr Inst=new Rtrnr(){};
}